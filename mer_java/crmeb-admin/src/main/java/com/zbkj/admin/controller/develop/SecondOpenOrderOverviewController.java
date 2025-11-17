package com.zbkj.admin.controller.develop;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.zbkj.admin.model.OrderTest;
import com.zbkj.admin.service.OrderTestService;
import com.zbkj.common.constants.DateConstants;
import com.zbkj.common.request.develop.BusinessDataResponse;
import com.zbkj.common.request.develop.OrderOverviewResponse;
import com.zbkj.common.request.develop.OrderTestDataResponse;
import com.zbkj.common.request.develop.ProductOverviewResponse;
import com.zbkj.common.result.CommonResult;
import com.zbkj.service.service.OrderService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Wrapper;
import java.util.List;


@Slf4j
@RestController
@RequestMapping("api/admin/merchant/order/overview/test")
@Api(tags = "二开接口订单概览控制器") //配合swagger使用
public class SecondOpenOrderOverviewController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private OrderTestService orderTestService;

    @ApiOperation(value = "订单概览")
    @RequestMapping(value = "/index/{merId}", method = RequestMethod.GET)
    public CommonResult<OrderOverviewResponse> indexProductOverview(@PathVariable Integer merId) {
        String today = DateUtil.date().toString(DateConstants.DATE_FORMAT_DATE);
        String yesterday = DateUtil.yesterday().toString(DateConstants.DATE_FORMAT_DATE);
        OrderOverviewResponse response = new OrderOverviewResponse();

        response.setOrderNum(orderService.getOrderNumByDate(merId, today));
        response.setYesterdayOrderNum(orderService.getOrderNumByDate(merId, yesterday));

        response.setSales(orderService.getPayOrderAmountByDate(merId, today));
        response.setYesterdaySales(orderService.getPayOrderAmountByDate(merId, yesterday));

        response.setRefundNum(orderService.getOrderRefundNumByDate(merId, today));
        response.setYesterdayRefundNum(orderService.getOrderRefundNumByDate(merId, yesterday));

        response.setRefund(orderService.getRefundByDate(merId, today));
        response.setYesterdayRefund(orderService.getRefundByDate(merId, yesterday));

        response.setObligation(orderTestService.getNumberByType(merId, today, 0));
        response.setYesterdayObligation(orderTestService.getNumberByType(merId, yesterday, 0));

        response.setPendingShipment(orderTestService.getNumberByType(merId, today, 1));
        response.setYesterdayPendingShipment(orderTestService.getNumberByType(merId, yesterday, 1));

        response.setPendingReceipt(orderTestService.getNumberByType(merId, today, 2));
        response.setYesterdayPendingReceipt(orderTestService.getNumberByType(merId, yesterday, 2));

        return CommonResult.success(response);
    }

    @ApiOperation(value = "经营数据")
    @RequestMapping(value = "/business/{merId}/{dateLimit}", method = RequestMethod.GET)
    public CommonResult<List<OrderTestDataResponse>> businessData(@PathVariable Integer merId, @PathVariable Integer dateLimit) {
        List<OrderTestDataResponse> orderTestDataResponseList = orderTestService.getBusinessBy(merId, dateLimit);
        return CommonResult.success(orderTestDataResponseList);
    }


}



