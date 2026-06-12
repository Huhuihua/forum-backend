package com.huihua.forum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huihua.forum.common.constants.RedisConstants;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.user.LoginReq;
import com.huihua.forum.pojo.user.RegisterReq;
import com.huihua.forum.pojo.user.User;
import com.huihua.forum.mapper.UserMapper;
import com.huihua.forum.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Override
    public R<Map<String, Object>> login(LoginReq loginReq) {
        String inputUsername = loginReq.getUsername();
        String inputPassword = loginReq.getPassword();
        LambdaQueryWrapper<User> userLambdaQueryWrapper = new LambdaQueryWrapper<>();
        userLambdaQueryWrapper.eq(User::getUsername, inputUsername);
        User user = userMapper.selectOne(userLambdaQueryWrapper);
        if(user == null){
            return R.error("用户不存在");
        }
        String password = user.getPassword();
        if(inputPassword.equals(password)){
            String token = UUID.randomUUID().toString();
            String key = RedisConstants.LOGIN_TOKEN_KEY + token;
            stringRedisTemplate.opsForValue().set(key,
                    user.getUsername(),
                    RedisConstants.LOGIN_USER_TTL,
                    TimeUnit.MINUTES);
            // 返回用户信息和token
            Map<String, Object> result = new HashMap<>();
            result.put("user", user);
            result.put("token", token);
            return R.ok(result);
        }else {
            return R.error("登录失败");
        }
    }

    @Override
    public R sendCode(String username) {
        // 1. 简单校验手机号格式
        if (!username.matches("^1[3-9]\\d{9}$")) {
            return R.error("手机号格式不正确");
        }
        // 2. 生成6位随机数字验证码
        String code = String.valueOf((int)((Math.random()*9+1)*100000));

        // 3. 存入 Redis，设置过期时间为 3 分钟 (180秒)
        // Key建议加上前缀，方便管理，例如 "code:register:13800138000"
        String redisKey = "code:register:" + username;
        stringRedisTemplate.opsForValue().set(redisKey, code, 3, TimeUnit.MINUTES);

        // 4. 模拟发送短信（实际项目这里调用阿里云/腾讯云短信API）
        System.out.println("【模拟短信】发送给 " + username + " 的验证码是：" + code);
        return R.ok("验证码是:" + code);
    }

    @Override
    public R<User> register(RegisterReq registerReq) {
        // 1. 构建 Redis 的 Key
        String redisKey = "code:register:" + registerReq.getUsername();

        // 2. 从 Redis 获取验证码
        String realCode = stringRedisTemplate.opsForValue().get(redisKey);

        // 3. 校验验证码
        if (realCode == null) {
            return R.error("验证码已过期或未发送");
        }
        if (!realCode.equals(registerReq.getCode())) {
            return R.error("验证码错误");
        }

        // 4. 【重要】校验通过后，立即删除 Redis 中的验证码（一次性有效）
        stringRedisTemplate.delete(redisKey);

        // 5. 检查用户是否已存在
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", registerReq.getUsername());
        if (userMapper.selectCount(wrapper) > 0) {
            return R.error("该手机号已注册");
        }
        User user = new User();
        user.setUsername(registerReq.getUsername());
        // 6. 密码加密（企业级必须加密，不能存明文）
        user.setPassword(registerReq.getPassword());
        user.setNickname(registerReq.getNickname());
        userMapper.insert(user);

        return R.ok(user);
    }


}
