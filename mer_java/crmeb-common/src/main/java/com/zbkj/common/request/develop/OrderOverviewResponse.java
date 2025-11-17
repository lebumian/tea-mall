package com.zbkj.common.request.develop;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;


@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "OrderOverviewResponse", description = "订单概览统计数据对象")
public class OrderOverviewResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "今日订单量")
    private Integer orderNum;

    @ApiModelProperty(value = "昨日订单量")
    private Integer yesterdayOrderNum;

    @ApiModelProperty(value = "今日销售额")
    private BigDecimal sales;

    @ApiModelProperty(value = "昨日销售额")
    private BigDecimal yesterdaySales;

    @ApiModelProperty(value = "今日退款件数")
    private Integer refundNum;

    @ApiModelProperty(value = "昨日退款件数")
    private Integer yesterdayRefundNum;

    @ApiModelProperty(value = "今日退款金额")
    private BigDecimal refund;

    @ApiModelProperty(value = "昨日退款金额")
    private BigDecimal yesterdayRefund;

    @ApiModelProperty(value = "今日待付款")
    private Integer obligation;

    @ApiModelProperty(value = "昨日待付款")
    private Integer yesterdayObligation;

    @ApiModelProperty(value = "今日待发货")
    private Integer pendingShipment;

    @ApiModelProperty(value = "昨日待发货")
    private Integer yesterdayPendingShipment;

    @ApiModelProperty(value = "今日待收货")
    private Integer pendingReceipt;

    @ApiModelProperty(value = "昨日待收货")
    private Integer yesterdayPendingReceipt;

}
