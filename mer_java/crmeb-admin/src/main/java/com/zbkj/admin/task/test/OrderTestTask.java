package com.zbkj.admin.task.test;

import cn.hutool.core.date.DateUtil;
import com.zbkj.admin.service.MarketingActivityService;
import com.zbkj.admin.service.OrderTestService;
import com.zbkj.admin.task.coupon.CouponOverdueTask;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component("OrderTestTask")
public class OrderTestTask {

    //日志
    private static final Logger logger = LoggerFactory.getLogger(CouponOverdueTask.class);

    @Autowired
    private OrderTestService orderTestService;

    /**
     * 每天凌晨1点执行
     */
    public void saveOrderTest() {
        // cron : 0 0 1 * * ?
        logger.info("---OrderTestTask saveOrderTest------produce Data with fixed rate task: Execution Time - {}", DateUtil.date());
        try {
            orderTestService.saveOrderTest();
        } catch (Exception e) {
            e.printStackTrace();
            logger.error("OrderTestTask.saveOrderTest" + " | msg : " + e.getMessage());
        }
    }

}
