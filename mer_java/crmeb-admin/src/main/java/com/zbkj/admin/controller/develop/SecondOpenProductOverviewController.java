package com.zbkj.admin.controller.develop;

import com.zbkj.admin.service.AdminHomeService;
import com.zbkj.common.request.develop.BusinessDataResponse;
import com.zbkj.common.request.develop.ProductOverviewResponse;
import com.zbkj.common.request.develop.RankingTestResponse;
import com.zbkj.common.result.CommonResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.List;


@Slf4j
@RestController
@RequestMapping("api/admin/merchant/product/overview/test")
@Api(tags = "二开接口商品概览控制器") //配合swagger使用
public class SecondOpenProductOverviewController {

    @Autowired
    private AdminHomeService adminHomeService;

    @ApiOperation(value = "商品概览")
    @RequestMapping(value = "/index/{merId}", method = RequestMethod.GET)
    public CommonResult<ProductOverviewResponse> indexProductOverview(@PathVariable Integer merId) {
        ProductOverviewResponse productOverviewResponse = adminHomeService.indexProductOverview(merId);
        return CommonResult.success(productOverviewResponse);
    }

    @ApiOperation(value = "经营数据")
    @RequestMapping(value = "/business/{merId}/{dateLimit}", method = RequestMethod.GET)
    public CommonResult<List<BusinessDataResponse>> businessData(@PathVariable Integer merId, @PathVariable Integer dateLimit) {
        List<BusinessDataResponse> businessDataResponse = adminHomeService.getBusinessData(merId, dateLimit);
        return CommonResult.success(businessDataResponse);
    }

    @ApiOperation(value = "商品支付排行榜")
    @RequestMapping(value = "/pay/ranking/{merId}", method = RequestMethod.GET)
    public CommonResult<List<RankingTestResponse>> getPayRanking(@PathVariable Integer merId) {

        return CommonResult.success(adminHomeService.productPayRanking(merId));
    }

    @ApiOperation(value = "商品访客排行榜")
    @RequestMapping(value = "/view/ranking/{merId}", method = RequestMethod.GET)
    public CommonResult<List<RankingTestResponse>> getPageViewRanking(@PathVariable Integer merId) {

        return CommonResult.success(adminHomeService.productPageViewRanking(merId));
    }

}



