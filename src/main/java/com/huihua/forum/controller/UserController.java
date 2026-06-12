package com.huihua.forum.controller;

import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.huihua.forum.common.constants.RedisConstants;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.user.LoginReq;
import com.huihua.forum.pojo.user.RegisterReq;
import com.huihua.forum.pojo.user.User;
import com.huihua.forum.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @PostMapping("/login")
    public R<Map<String, Object>> login(@RequestBody LoginReq loginReq) {
        return userService.login(loginReq);
    }

    @PostMapping("/register")
    public R<User> register(@RequestBody RegisterReq registerReq) {
        return userService.register(registerReq);
    }

    @PostMapping("/sendCode")
    public R senCode(@RequestParam String username){
        return userService.sendCode(username);
    }

    @PostMapping("/logout")
    public R logout(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        String s = RedisConstants.LOGIN_TOKEN_KEY + token;
        if(StringUtils.isNotBlank(s)){
            stringRedisTemplate.delete(s);
        }
        return R.ok("登出成功");
    }
}
