package com.zbkj.service.service.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.github.pagehelper.PageInfo;
import com.zbkj.common.constants.DateConstants;
import com.zbkj.common.exception.CrmebException;
import com.zbkj.common.model.admin.SystemAdmin;
import com.zbkj.common.model.merchant.Merchant;
import com.zbkj.common.model.product.Product;
import com.zbkj.common.model.record.ProductDayRecord;
import com.zbkj.common.model.user.User;
import com.zbkj.common.request.ProductRankingRequest;
import com.zbkj.common.request.develop.BusinessDataResponse;
import com.zbkj.common.request.develop.ProductOverviewResponse;
import com.zbkj.common.request.develop.RankingTestRequest;
import com.zbkj.common.request.develop.RankingTestResponse;
import com.zbkj.common.response.*;
import com.zbkj.common.result.CommonResultCode;
import com.zbkj.service.dao.HomeTestDao;
import com.zbkj.service.service.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户表 服务实现类
 * +----------------------------------------------------------------------
 * | CRMEB [ CRMEB赋能开发者，助力企业发展 ]
 * +----------------------------------------------------------------------
 * | Copyright (c) 2016~2023 https://www.crmeb.com All rights reserved.
 * +----------------------------------------------------------------------
 * | Licensed CRMEB并不是自由软件，未经许可不能去掉CRMEB相关版权
 * +----------------------------------------------------------------------
 * | Author: CRMEB Team <admin@crmeb.com>
 * +----------------------------------------------------------------------
 */
@Service
public class HomeServiceImpl implements HomeService {

    @Autowired
    private HomeTestDao homeTestDao;

    @Autowired
    private OrderService orderService;
    @Autowired
    private UserService userService;
    @Autowired
    private UserVisitRecordService userVisitRecordService;
    @Autowired
    private ProductService productService;
    @Autowired
    private MerchantService merchantService;
    @Autowired
    private RefundOrderService refundOrderService;
    @Autowired
    private UserMerchantCollectService userMerchantCollectService;
    @Autowired
    private ProductDayRecordService productDayRecordService;
    @Autowired
    private MerchantDayRecordService merchantDayRecordService;


    /**
     * 商品概览（二开）
     * @return
     */
    @Override
    public ProductOverviewResponse indexProductOverview(Integer merId) {
        String today = DateUtil.date().toString(DateConstants.DATE_FORMAT_DATE);
        String yesterday = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
        ProductOverviewResponse response = new ProductOverviewResponse();

        response.setProductVisitorsNum(productDayRecordService.getProductVisitorsNumByDate(merId, today));
        response.setYesterdayProductVisitorsNum(productDayRecordService.getProductVisitorsNumByDate(merId, yesterday));

        response.setVisitorsNum(merchantDayRecordService.getVisitorsByDate(merId, today));
        response.setYesterdayVisitorsNum(merchantDayRecordService.getVisitorsByDate(merId, yesterday));

        response.setOrderNum(orderService.getOrderNumByDate(merId, today));
        response.setYesterdayOrderNum(orderService.getOrderNumByDate(merId, yesterday));

        response.setSales(orderService.getPayOrderAmountByDate(merId, today));
        response.setYesterdaySales(orderService.getPayOrderAmountByDate(merId, yesterday));

        response.setRefundNum(orderService.getOrderRefundNumByDate(merId, today));
        response.setYesterdayRefundNum(orderService.getOrderRefundNumByDate(merId, yesterday));

        response.setRefund(orderService.getRefundByDate(merId, today));
        response.setYesterdayRefund(orderService.getRefundByDate(merId, yesterday));

        return response;
    }


    /**
     * 经营数据（二开）
     * @return
     */
    @Override
    public List<BusinessDataResponse> getBusinessData(Integer merId, Integer dateLimit) {
        String startDate = "";
        String endDate = "";
        DateTime date = DateUtil.date();
        List<BusinessDataResponse> businessData = new ArrayList<>();
        switch (dateLimit){
            case 1:
                startDate = DateUtil.offsetDay(date, -7).toString(DateConstants.DATE_FORMAT_DATE);
                endDate = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
                for (int i = 0; i < 7; i++) {
                    BusinessDataResponse businessDataResponse = new BusinessDataResponse();
                    businessDataResponse.setDate(DateUtil.offsetDay(date, -7 + i));
                    businessData.add(businessDataResponse);
                }
                break;
            case 2:
                startDate = DateUtil.offsetDay(date, -14).toString(DateConstants.DATE_FORMAT_DATE);
                endDate = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
                for (int i = 0; i < 14; i++) {
                    BusinessDataResponse businessDataResponse = new BusinessDataResponse();
                    businessDataResponse.setDate(DateUtil.offsetDay(date, -14 + i));
                    businessData.add(businessDataResponse);
                }
                break;
            case 3:
                startDate = DateUtil.offsetDay(date, -30).toString(DateConstants.DATE_FORMAT_DATE);
                endDate = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
                for (int i = 0; i < 30; i++) {
                    BusinessDataResponse businessDataResponse = new BusinessDataResponse();
                    businessDataResponse.setDate(DateUtil.offsetDay(date, -30 + i));
                    businessData.add(businessDataResponse);
                }
                break;
        }
        //商品浏览量
        List<BusinessDataResponse> businessDataOne = homeTestDao.getBusinessDataOne(merId, startDate, endDate);
        //访客数
        List<BusinessDataResponse> businessDataTwo = homeTestDao.getBusinessDataTwo(merId, startDate, endDate);
        //支付金额
        List<BusinessDataResponse> businessDataThree = homeTestDao.getBusinessDataThree(merId, startDate, endDate);
        //退款金额
        List<BusinessDataResponse> businessDataFour = homeTestDao.getBusinessDataFour(merId, startDate, endDate);

        for (BusinessDataResponse businessDatum : businessData) {

            if (businessDataOne != null) {
                for (BusinessDataResponse dataResponse : businessDataOne) {
                    if (DateUtil.isSameDay(businessDatum.getDate(), dataResponse.getDate())) {
                        businessDatum.setProductVisitorsNum(dataResponse.getProductVisitorsNum());
                    }
                }
            }
            if (businessDataTwo != null) {
                for (BusinessDataResponse dataResponse : businessDataTwo) {
                    if (DateUtil.isSameDay(businessDatum.getDate(), dataResponse.getDate())) {
                        businessDatum.setVisitorsNum(dataResponse.getVisitorsNum());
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

    /**
     * 首页数据
     * @return HomeRateResponse
     */
    @Override
    public HomeRateResponse indexMerchantDate(SystemAdmin systemAdmin) {
        String today = DateUtil.date().toString(DateConstants.DATE_FORMAT_DATE);
        String yesterday = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
        HomeRateResponse response = new HomeRateResponse();
        response.setSales(orderService.getPayOrderAmountByDate(systemAdmin.getMerId(), today));
        response.setYesterdaySales(orderService.getPayOrderAmountByDate(systemAdmin.getMerId(), yesterday));
        response.setOrderNum(orderService.getOrderNumByDate(systemAdmin.getMerId(), today));
        response.setYesterdayOrderNum(orderService.getOrderNumByDate(systemAdmin.getMerId(), yesterday));
        response.setFollowNum(userMerchantCollectService.getCountByMerId(systemAdmin.getMerId()));
        response.setVisitorsNum(merchantDayRecordService.getVisitorsByDate(systemAdmin.getMerId(), today));
        response.setYesterdayVisitorsNum(merchantDayRecordService.getVisitorsByDate(systemAdmin.getMerId(), yesterday));

        return response;
    }

    /**
     * 经营数据：
     * @return HomeOperatingMerDataResponse
     */
    @Override
    public HomeOperatingMerDataResponse operatingMerchantData(SystemAdmin systemAdmin) {
        HomeOperatingMerDataResponse response = new HomeOperatingMerDataResponse();
        response.setNotShippingOrderNum(orderService.getNotShippingNum(systemAdmin.getMerId()));
        response.setAwaitVerificationOrderNum(orderService.getAwaitVerificationNum(systemAdmin.getMerId()));
        response.setRefundingOrderNum(refundOrderService.getAwaitAuditNum(systemAdmin.getMerId()));
        response.setOnSaleProductNum(productService.getOnSaleNum(systemAdmin.getMerId()));
        response.setAwaitAuditProductNum(productService.getAwaitAuditNum(systemAdmin.getMerId()));
        return response;
    }

    /**
     * 平台端首页数据
     * @return PlatformHomeRateResponse
     */
    @Override
    public PlatformHomeRateResponse indexPlatformDate() {
        String today = DateUtil.date().toString(DateConstants.DATE_FORMAT_DATE);
        String yesterday = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
        PlatformHomeRateResponse response = new PlatformHomeRateResponse();
        response.setTodayNewUserNum(userService.getRegisterNumByDate(today));
        response.setYesterdayNewUserNum(userService.getRegisterNumByDate(yesterday));
        response.setPageviews(userVisitRecordService.getPageviewsByDate(today));
        response.setYesterdayPageviews(userVisitRecordService.getPageviewsByDate(yesterday));
        response.setTodayNewMerchantNum(merchantService.getNewNumByDate(today));
        response.setYesterdayNewMerchantNum(merchantService.getNewNumByDate(yesterday));
        response.setOrderNum(orderService.getOrderNumByDate(0, today));
        response.setYesterdayOrderNum(orderService.getOrderNumByDate(0, yesterday));
        response.setSales(orderService.getPayOrderAmountByDate(0, today));
        response.setYesterdaySales(orderService.getPayOrderAmountByDate(0, yesterday));
        response.setUserNum(userService.getTotalNum());
        response.setMerchantNum(merchantService.getAllCount());
        return response;
    }

    /**
     * 平台端首页经营数据
     * @return HomeOperatingDataResponse
     */
    @Override
    public HomeOperatingDataResponse operatingPlatformData() {
        HomeOperatingDataResponse response = new HomeOperatingDataResponse();
        response.setNotShippingOrderNum(orderService.getNotShippingNum(0));
        response.setAwaitVerificationOrderNum(orderService.getAwaitVerificationNum(0));
        response.setRefundingOrderNum(refundOrderService.getAwaitAuditNum(0));
        response.setOnSaleProductNum(productService.getOnSaleNum(0));
        response.setAwaitAuditProductNum(productService.getAwaitAuditNum(0));
        return response;
    }

    /**
     * 平台端首页获取用户渠道数据
     */
    @Override
    public List<UserChannelDataResponse> getUserChannelData() {
        List<User> userList = userService.getChannelData();
        return userList.stream().map(e -> {
            UserChannelDataResponse response = new UserChannelDataResponse();
            response.setRegisterType(e.getRegisterType());
            response.setNum(e.getPayCount());
            return response;
        }).collect(Collectors.toList());
    }

    /**
     * 商户端商品支付排行榜
     */
    @Override
    public List<ProductRankingResponse> merchantProductPayRanking(SystemAdmin systemAdmin) {
        Integer merId = systemAdmin.getMerId();
        ProductRankingRequest request = new ProductRankingRequest();
        request.setMerId(merId);
        request.setDateLimit(DateConstants.SEARCH_DATE_LATELY_7);
        request.setSortKey("salesAmount");
        PageInfo<ProductDayRecord> pageInfo = productDayRecordService.getRanking(request);
        List<ProductDayRecord> recordList = pageInfo.getList();
        List<ProductRankingResponse> list = CollUtil.newArrayList();
        if (CollUtil.isNotEmpty(recordList)) {
            for (ProductDayRecord record : recordList) {
                Product product = productService.getById(record.getProductId());
                ProductRankingResponse response = new ProductRankingResponse();
                BeanUtils.copyProperties(record, response);
                response.setSalesAmount(record.getOrderSuccessProductFee());
                response.setProductId(product.getId());
                response.setProName(product.getName());
                response.setImage(product.getImage());
                list.add(response);
            }
        }
        return list;
    }

    /**
     * 商品支付排行榜（二开）
     */
    @Override
    public List<RankingTestResponse> productPayRanking(Integer merId) {

        RankingTestRequest request = new RankingTestRequest();
        request.setDateLimit(DateConstants.SEARCH_DATE_LATELY_7);
        request.setSortKey("salesAmount");
        PageInfo<ProductDayRecord> pageInfo = productDayRecordService.getTestRanking(request, merId);
        List<ProductDayRecord> recordList = pageInfo.getList();
        List<RankingTestResponse> list = CollUtil.newArrayList();
        if (CollUtil.isNotEmpty(recordList)) {
            for (ProductDayRecord record : recordList) {
                Product product = productService.getById(record.getProductId());
                Merchant merchant = merchantService.getById(product.getMerId());
                RankingTestResponse response = new RankingTestResponse();
                BeanUtils.copyProperties(record, response);
                response.setSalesAmount(record.getOrderSuccessProductFee());
                response.setProductId(product.getId());
                response.setProName(product.getName());
                response.setImage(product.getImage());
                response.setMerId(product.getMerId());
                response.setMerName(merchant.getName());
                list.add(response);
            }
        }
        return list;
    }

    /**
     * 商品浏览量排行榜
     */
    @Override
    public List<ProductRankingResponse> merchantProductPageviewRanking(SystemAdmin systemAdmin) {
        Integer merId = systemAdmin.getMerId();
        ProductRankingRequest request = new ProductRankingRequest();
        request.setMerId(merId);
        request.setDateLimit(DateConstants.SEARCH_DATE_LATELY_7);
        request.setSortKey("pageviews");
        PageInfo<ProductDayRecord> pageInfo = productDayRecordService.getRanking(request);
        List<ProductDayRecord> recordList = pageInfo.getList();
        List<ProductRankingResponse> list = CollUtil.newArrayList();
        if (CollUtil.isNotEmpty(recordList)) {
            for (ProductDayRecord record : recordList) {
                Product product = productService.getById(record.getProductId());
                ProductRankingResponse response = new ProductRankingResponse();
                BeanUtils.copyProperties(record, response);
                response.setPageView(record.getPageView());
                response.setProductId(product.getId());
                response.setProName(product.getName());
                response.setImage(product.getImage());
                list.add(response);
            }
        }
        return list;
    }

    /**
     * 商品浏览量排行榜（二开）
     */
    @Override
    public List<RankingTestResponse> productPageViewRanking(Integer merId) {

        RankingTestRequest request = new RankingTestRequest();
        request.setDateLimit(DateConstants.SEARCH_DATE_LATELY_7);
        request.setSortKey("pageviews");
        PageInfo<ProductDayRecord> pageInfo = productDayRecordService.getTestRanking(request, merId);
        List<ProductDayRecord> recordList = pageInfo.getList();
        List<RankingTestResponse> list = CollUtil.newArrayList();
        if (CollUtil.isNotEmpty(recordList)) {
            for (ProductDayRecord record : recordList) {
                Product product = productService.getById(record.getProductId());
                Merchant merchant = merchantService.getById(product.getMerId());
                RankingTestResponse response = new RankingTestResponse();
                BeanUtils.copyProperties(record, response);
                response.setPageView(record.getPageView());
                response.setProductId(product.getId());
                response.setProName(product.getName());
                response.setImage(product.getImage());
                response.setMerId(product.getMerId());
                response.setMerName(merchant.getName());
                list.add(response);
            }
        }
        return list;
    }

}
