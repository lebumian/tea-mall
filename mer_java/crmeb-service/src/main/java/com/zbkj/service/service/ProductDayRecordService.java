package com.zbkj.service.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.pagehelper.PageInfo;
import com.zbkj.common.model.record.ProductDayRecord;
import com.zbkj.common.request.ProductRankingRequest;
import com.zbkj.common.request.develop.RankingTestRequest;

/**
 * ProductDayRecordService 接口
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
public interface ProductDayRecordService extends IService<ProductDayRecord> {

    /**
     * 通过日期获取商品浏览量（二开）
     * @param merId
     * @param date
     * @return
     */
    Integer getProductVisitorsNumByDate(Integer merId, String date);

    /**
     * 获取商品排行榜
     * @param request 查询参数
     * @return PageInfo
     */
    PageInfo<ProductDayRecord> getRanking(ProductRankingRequest request);

    /**
     * 获取商品排行榜(二开)
     * @param request 查询参数
     * @return PageInfo
     */
    PageInfo<ProductDayRecord> getTestRanking(RankingTestRequest request, Integer merId);
}