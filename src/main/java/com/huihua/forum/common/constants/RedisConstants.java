package com.huihua.forum.common.constants;

public class RedisConstants {
    // 格式：login:token:{具体的token值}
    public static final String LOGIN_TOKEN_KEY = "login:token:";
    // 用户登录态有效期，例如 30 分钟
    public static final long LOGIN_USER_TTL = 30L;
}
