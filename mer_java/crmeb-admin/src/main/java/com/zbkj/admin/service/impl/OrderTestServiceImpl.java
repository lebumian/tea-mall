package com.zbkj.admin.service.impl;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zbkj.admin.dao.OrderTestDao;
import com.zbkj.admin.model.OrderTest;
import com.zbkj.admin.model.OrderTestMap;
import com.zbkj.admin.service.OrderTestService;
import com.zbkj.common.constants.DateConstants;
import com.zbkj.common.model.order.Order;
import com.zbkj.common.request.develop.BusinessDataResponse;
import com.zbkj.common.request.develop.OrderTestDataResponse;
import com.zbkj.service.dao.HomeTestDao;
import com.zbkj.service.dao.OrderDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;


@Service
public class OrderTestServiceImpl extends ServiceImpl<OrderTestDao, OrderTest> implements OrderTestService {

    @Autowired
    private OrderTestDao orderTestDao;

    @Autowired
    private HomeTestDao homeTestDao;


    @Override
    public void saveOrderTest() {
        SimpleDateFormat sf = new SimpleDateFormat("yyyy-MM-dd");
        //待付款
        List<OrderTestMap> list = orderTestDao.getByType(0);
        for (OrderTestMap orderTestMap : list) {
            OrderTest orderTest = new OrderTest();
            orderTest.setMerId(orderTestMap.getMerId());
            orderTest.setNumber(orderTestMap.getNumber());
            orderTest.setDate(sf.format(new Date()));
            orderTest.setType(0);
            orderTestDao.insert(orderTest);
        }

        //待发货
        List<OrderTestMap> list1 = orderTestDao.getByType(1);
        for (OrderTestMap orderTestMap : list1) {
            OrderTest orderTest = new OrderTest();
            orderTest.setMerId(orderTestMap.getMerId());
            orderTest.setNumber(orderTestMap.getNumber());
            orderTest.setDate(sf.format(new Date()));
            orderTest.setType(1);
            orderTestDao.insert(orderTest);
        }

        //待收货
        List<OrderTestMap> list2 = orderTestDao.getByType(4);
        for (OrderTestMap orderTestMap : list2) {
            OrderTest orderTest = new OrderTest();
            orderTest.setMerId(orderTestMap.getMerId());
            orderTest.setNumber(orderTestMap.getNumber());
            orderTest.setDate(sf.format(new Date()));
            orderTest.setType(2);
            orderTestDao.insert(orderTest);
        }
    }

    @Override
    public Integer getNumberByType(Integer merId, String date, Integer type) {
        QueryWrapper<OrderTest> wrapper = new QueryWrapper<>();
        wrapper.select("id");
        if (merId > 0) {
            wrapper.eq("mer_id", merId);
        }
        wrapper.eq("type", type);
        wrapper.apply("date_format(date, '%Y-%m-%d') = {0}", date);
        return orderTestDao.selectCount(wrapper);
    }

    @Override
    public List<OrderTestDataResponse> getBusinessBy(Integer merId, Integer dateLimit) {
        String startDate = "";
        String endDate = "";
        DateTime date = DateUtil.date();
        List<OrderTestDataResponse> businessData = new ArrayList<>();
        switch (dateLimit){
            case 1:
                startDate = DateUtil.offsetDay(date, -7).toString(DateConstants.DATE_FORMAT_DATE);
                endDate = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
                for (int i = 0; i < 7; i++) {
                    OrderTestDataResponse orderTestDataResponse = new OrderTestDataResponse();
                    orderTestDataResponse.setDate(DateUtil.offsetDay(date, -7 + i));
                    businessData.add(orderTestDataResponse);
                }
                break;
            case 2:
                startDate = DateUtil.offsetDay(date, -14).toString(DateConstants.DATE_FORMAT_DATE);
                endDate = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
                for (int i = 0; i < 14; i++) {
                    OrderTestDataResponse orderTestDataResponse = new OrderTestDataResponse();
                    orderTestDataResponse.setDate(DateUtil.offsetDay(date, -14 + i));
                    businessData.add(orderTestDataResponse);
                }
                break;
            case 3:
                startDate = DateUtil.offsetDay(date, -30).toString(DateConstants.DATE_FORMAT_DATE);
                endDate = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
                for (int i = 0; i < 30; i++) {
                    OrderTestDataResponse orderTestDataResponse = new OrderTestDataResponse();
                    orderTestDataResponse.setDate(DateUtil.offsetDay(date, -30 + i));
                    businessData.add(orderTestDataResponse);
                }
                break;
        }
        //订单数量
        List<OrderTestDataResponse> businessDataOne = orderTestDao.getBusinessDataOne(merId, startDate, endDate);
        //退款订单数
        List<OrderTestDataResponse> businessDataTwo = orderTestDao.getBusinessDataTwo(merId, startDate, endDate);
        //支付金额
        List<BusinessDataResponse> businessDataThree = homeTestDao.getBusinessDataThree(merId, startDate, endDate);
        //退款金额
        List<BusinessDataResponse> businessDataFour = homeTestDao.getBusinessDataFour(merId, startDate, endDate);

        for (OrderTestDataResponse businessDatum : businessData) {

            if (businessDataOne != null) {
                for (OrderTestDataResponse dataResponse : businessDataOne) {
                    if (DateUtil.isSameDay(businessDatum.getDate(), dataResponse.getDate())) {
                        businessDatum.setSalesAmountNum(dataResponse.getSalesAmountNum());
                    }
                }
            }
            if (businessDataTwo != null) {
                for (OrderTestDataResponse dataResponse : businessDataTwo) {
                    if (DateUtil.isSameDay(businessDatum.getDate(), dataResponse.getDate())) {
                        businessDatum.setRefundAmountNum(dataResponse.getRefundAmountNum());
                    }
                }
            }
            if (businessDataThree != null) {
                for (BusinessDataResponse dataResponse : businessDataThree) {
                    if (DateUtil.isSameDay(businessDatum.getDate(), dataResponse.getDate())) {
                        businessDatum.setSalesAmount(dataResponse.getSalesAmount());
                    }
                }
            }
            if (businessDataFour != null) {
                for (BusinessDataResponse dataResponse : businessDataFour) {
                    if (DateUtil.isSameDay(businessDatum.getDate(), dataResponse.getDate())) {
                        businessDatum.setRefundAmount(dataResponse.getRefundAmount());
                    }
                }
            }
        }
        return businessData;
    }

}

