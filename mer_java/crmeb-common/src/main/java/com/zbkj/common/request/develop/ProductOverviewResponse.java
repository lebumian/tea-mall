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
@ApiModel(value = "ProductOverviewResponse", description = "商品概览统计数据对象")
public class ProductOverviewResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "今日商品浏览量")
    private Integer productVisitorsNum;

    @ApiModelProperty(value = "昨日商品浏览量")
    private Integer yesterdayProductVisitorsNum;

    @ApiModelProperty(value = "今日门店访问量")
    private Integer visitorsNum;

    @ApiModelProperty(value = "昨日门店访问量")
    private Integer yesterdayVisitorsNum;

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


}
