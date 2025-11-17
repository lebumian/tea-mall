package com.zbkj.admin.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zbkj.admin.model.OrderTest;
import com.zbkj.common.request.develop.OrderTestDataResponse;

import java.util.List;


public interface OrderTestService extends IService<OrderTest> {

    void saveOrderTest();

    /**
     * 通过日期获取0 待付款、1 待发货、2 待收货
     * @param date 日期，yyyy-MM-dd格式
     * @return Integer
     */
    Integer getNumberByType(Integer merId, String date, Integer type);

    /**
     * 经营数据
     * @param merId
     * @param dateLimit
     * @return
     */
    List<OrderTestDataResponse> getBusinessBy(Integer merId, Integer dateLimit);


}
