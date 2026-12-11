package com.ruoyi.web.task;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import com.ruoyi.system.service.ISysLogininforService;

/**
 * 后台登录日志只留 7 天，避免扫登录把 sys_logininfor 撑到几个 G
 */
@Component
public class LoginLogCleanTask
{
    private static final Logger log = LoggerFactory.getLogger(LoginLogCleanTask.class);

    @Autowired
    private ISysLogininforService logininforService;

    @Scheduled(cron = "0 25 3 * * ?")
    public void clean()
    {
        int n = logininforService.deleteExpired(7);
        if (n > 0)
        {
            log.warn("清理过期登录日志 {} 条", Integer.valueOf(n));
        }
    }
}
