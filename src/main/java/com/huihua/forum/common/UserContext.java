package com.huihua.forum.common;

import com.huihua.forum.pojo.user.User;

public class UserContext {
    // 1. 定义一个 ThreadLocal 变量，泛型为用户ID的类型（通常是 Long）
    private static final ThreadLocal<User> tl = new ThreadLocal<>();

    /**
     * 保存当前登录用户的 ID 到当前线程
     */
    public static void saveUser(User user) {
        tl.set(user);
    }

    /**
     * 获取当前登录用户的 ID
     */
    public static User getUser() {
        return tl.get();
    }

    /**
     * 【关键】移除当前线程中的用户 ID
     * 必须在请求结束时调用，防止内存泄漏和数据串扰
     */
    public static void remove() {
        tl.remove();
    }
}
