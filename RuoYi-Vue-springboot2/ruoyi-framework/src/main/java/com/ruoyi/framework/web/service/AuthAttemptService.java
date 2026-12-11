package com.ruoyi.framework.web.service;

import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.ruoyi.common.constant.CacheConstants;
import com.ruoyi.common.core.redis.RedisCache;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.common.utils.ip.IpUtils;

/**
 * 登录/注册失败计数：邀请码按 IP，谷歌验证按用户名（不绑 IP）。
 */
@Component
public class AuthAttemptService
{
    private static final String TOO_FAST = "操作过于频繁，请稍后再试";

    private static final int INVITE_MAX = 8;

    private static final int INVITE_LOCK_MINUTES = 15;

    /** 同一用户名 1 分钟内谷歌码失败次数上限 */
    private static final int GOOGLE_MAX = 5;

    private static final int GOOGLE_FAIL_WINDOW_MINUTES = 1;

    /** 达到上限后锁定分钟数 */
    private static final int GOOGLE_LOCK_MINUTES = 15;

    @Autowired
    private RedisCache redisCache;

    public void assertInviteAllowed()
    {
        assertAllowed(inviteKey(), INVITE_MAX);
    }

    public void recordInviteFail()
    {
        increase(inviteKey(), INVITE_LOCK_MINUTES);
    }

    public void clearInviteFail()
    {
        redisCache.deleteObject(inviteKey());
    }

    public void assertGoogleAllowed(String username)
    {
        Integer locked = redisCache.getCacheObject(googleLockKey(username));
        if (locked != null)
        {
            throw new ServiceException(TOO_FAST);
        }
        assertAllowed(googleFailKey(username), GOOGLE_MAX);
    }

    public void recordGoogleFail(String username)
    {
        String failKey = googleFailKey(username);
        increase(failKey, GOOGLE_FAIL_WINDOW_MINUTES);
        Integer n = redisCache.getCacheObject(failKey);
        if (n != null && n.intValue() >= GOOGLE_MAX)
        {
            redisCache.setCacheObject(googleLockKey(username), Integer.valueOf(1),
                    Integer.valueOf(GOOGLE_LOCK_MINUTES), TimeUnit.MINUTES);
        }
    }

    public void clearGoogleFail(String username)
    {
        redisCache.deleteObject(googleFailKey(username));
        redisCache.deleteObject(googleLockKey(username));
    }

    private void assertAllowed(String key, int max)
    {
        Integer n = redisCache.getCacheObject(key);
        if (n != null && n.intValue() >= max)
        {
            throw new ServiceException(TOO_FAST);
        }
    }

    private void increase(String key, int lockMinutes)
    {
        Integer n = redisCache.getCacheObject(key);
        if (n == null)
        {
            n = Integer.valueOf(0);
        }
        redisCache.setCacheObject(key, Integer.valueOf(n.intValue() + 1), Integer.valueOf(lockMinutes), TimeUnit.MINUTES);
    }

    private String inviteKey()
    {
        return CacheConstants.INVITE_FAIL_IP_KEY + StringUtils.nvl(IpUtils.getIpAddr(), "unknown");
    }

    private String googleFailKey(String username)
    {
        return CacheConstants.GOOGLE_FAIL_KEY + normalizeUser(username);
    }

    private String googleLockKey(String username)
    {
        return CacheConstants.GOOGLE_LOCK_KEY + normalizeUser(username);
    }

    private String normalizeUser(String username)
    {
        return StringUtils.nvl(username, "").trim().toLowerCase();
    }
}
