package com.zbkj.service.dao;

import com.zbkj.common.model.order.Order;
import com.zbkj.common.request.develop.BusinessDataResponse;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

public interface HomeTestDao {


    List<BusinessDataResponse> getBusinessDataOne(@Param(value = "merId") Integer merId, @Param(value = "startDate") String startDate, @Param(value = "endDate") String endDate);

    List<BusinessDataResponse> getBusinessDataTwo(@Param(value = "merId") Integer merId, @Param(value = "startDate") String startDate, @Param(value = "endDate") String endDate);

    List<BusinessDataResponse> getBusinessDataThree(@Param(value = "merId") Integer merId, @Param(value = "startDate") String startDate, @Param(value = "endDate") String endDate);

    List<BusinessDataResponse> getBusinessDataFour(@Param(value = "merId") Integer merId, @Param(value = "startDate") String startDate, @Param(value = "endDate") String endDate);

}
