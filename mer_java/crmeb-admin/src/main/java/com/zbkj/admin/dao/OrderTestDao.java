package com.zbkj.admin.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zbkj.admin.model.OrderTest;
import com.zbkj.admin.model.OrderTestMap;
import com.zbkj.common.request.develop.BusinessDataResponse;
import com.zbkj.common.request.develop.OrderTestDataResponse;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


public interface OrderTestDao extends BaseMapper<OrderTest> {

    List<OrderTestMap> getByType(@Param(value = "type")Integer type);

    List<OrderTestDataResponse> getBusinessDataOne(@Param(value = "merId") Integer merId, @Param(value = "startDate") String startDate, @Param(value = "endDate") String endDate);

    List<OrderTestDataResponse> getBusinessDataTwo(@Param(value = "merId") Integer merId, @Param(value = "startDate") String startDate, @Param(value = "endDate") String endDate);


}
