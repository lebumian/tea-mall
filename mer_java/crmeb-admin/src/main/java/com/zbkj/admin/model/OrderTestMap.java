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

public class OrderTestMap implements Serializable {

    private static final long serialVersionUID=1L;

    @ApiModelProperty(value = "数量")
    private Integer number;


    @ApiModelProperty(value = "商户id")
    private Integer merId;


}
