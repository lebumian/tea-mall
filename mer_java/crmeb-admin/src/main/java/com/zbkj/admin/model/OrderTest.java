package com.zbkj.admin.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("eb_order_test_task")
@ApiModel(value="OrderTest对象", description="定时任务(0 待付款、1 待发货、2 待收货)")
public class OrderTest implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "数量")
    private Integer number;

    @ApiModelProperty(value = "分类（0 待付款、1 待发货、2 待收货）")
    private Integer type;

    @ApiModelProperty(value = "创建时间")
    private String date;

    @ApiModelProperty(value = "商户id")
    private Integer merId;


}
