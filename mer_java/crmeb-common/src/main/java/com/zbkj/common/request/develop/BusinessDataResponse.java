package com.zbkj.common.request.develop;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;


@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@ApiModel(value = "BusinessDataResponse", description = "经营数据响应对象")
public class BusinessDataResponse implements Serializable {

    private static final long serialVersionUID = 3362714265772774491L;


    @ApiModelProperty(value = "商品浏览量")
    private Integer productVisitorsNum;

    @ApiModelProperty(value = "访客数")
    private Integer visitorsNum;

    @ApiModelProperty(value = "支付金额")
    private BigDecimal salesAmount;

    @ApiModelProperty(value = "退款金额")
    private BigDecimal refundAmount;

    @ApiModelProperty(value = "日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date date;


}
