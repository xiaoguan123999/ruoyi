package com.ruoyi.common.constant;

/**
 * 缓存的key 常量
 * 
 * @author ruoyi
 */
public class CacheConstants
{
    /**
     * 登录用户 redis key
     */
    public static final String LOGIN_TOKEN_KEY = "login_tokens:";

    /**
     * App会员登录 redis key
     */
    public static final String APP_LOGIN_TOKEN_KEY = "app_login_tokens:";

    /**
     * 验证码 redis key
     */
    public static final String CAPTCHA_CODE_KEY = "captcha_codes:";

    /**
     * 参数管理 cache key
     */
    public static final String SYS_CONFIG_KEY = "sys_config:";

    /**
     * 字典管理 cache key
     */
    public static final String SYS_DICT_KEY = "sys_dict:";

    /**
     * 防重提交 redis key
     */
    public static final String REPEAT_SUBMIT_KEY = "repeat_submit:";

    /**
     * 限流 redis key
     */
    public static final String RATE_LIMIT_KEY = "rate_limit:";

    /**
     * 登录账户密码错误次数 redis key
     */
    public static final String PWD_ERR_CNT_KEY = "pwd_err_cnt:";

    /**
     * App 注册邀请码失败次数 redis key
     */
    public static final String INVITE_FAIL_IP_KEY = "invite_fail_ip:";

    /**
     * 后台谷歌验证失败次数 redis key（按用户名，不绑 IP）
     */
    public static final String GOOGLE_FAIL_KEY = "google_fail:";

    /**
     * 后台谷歌验证锁定 redis key（按用户名，不绑 IP）
     */
    public static final String GOOGLE_LOCK_KEY = "google_lock:";
}
