package com.huihua.forum.pojo.user;

import lombok.Data;

@Data
public class RegisterReq {
    private String username;
    /**
     * 密码
     * 存储加密后的密码字符串
     */
    private String password;

    /**
     * 昵称 (展示名称)
     * 在帖子、评论区展示给其他人看的名字
     */
    private String nickname;

    private String code;

}
