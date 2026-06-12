package com.huihua.forum.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.user.LoginReq;
import com.huihua.forum.pojo.user.RegisterReq;
import com.huihua.forum.pojo.user.User;

import java.util.Map;

public interface UserService extends IService<User> {
    R<Map<String, Object>> login(LoginReq loginReq);

    R<User> register(RegisterReq registerReq);

    R sendCode(String username);

}
