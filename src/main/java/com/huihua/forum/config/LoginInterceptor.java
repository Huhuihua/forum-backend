package com.huihua.forum.config;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.huihua.forum.common.UserContext;
import com.huihua.forum.common.constants.RedisConstants;
import com.huihua.forum.mapper.UserMapper;
import com.huihua.forum.pojo.user.User;
import io.micrometer.common.util.StringUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.concurrent.TimeUnit;
@Configuration
public class LoginInterceptor implements HandlerInterceptor {
    @Autowired
    private StringRedisTemplate stringRedisTemplate;
    @Autowired
    private UserMapper userMapper;
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 获取请求头中的 Token
        String token = request.getHeader("Authorization"); // 或者你定义的 header 名称

        if (StringUtils.isBlank(token)) {
            response.setStatus(401);
            return false;
        }

        // 2. 去 Redis 查询
        String key = RedisConstants.LOGIN_TOKEN_KEY + token;
        String username = stringRedisTemplate.opsForValue().get(key);

        // 3. 判断是否存在
        if (username == null) {
            // Token 无效或已过期（Redis自动删了）或已登出
            response.setStatus(401);
            return false;
        }

        // 4. 【关键】刷新有效期 (续命)
        // 只要用户还在操作，就重置为 30 分钟后过期
        stringRedisTemplate.expire(key, RedisConstants.LOGIN_USER_TTL, TimeUnit.MINUTES);

        // 5. 将用户信息存入 ThreadLocal (方便 Controller 随时取用)
        QueryWrapper<User> userQueryWrapper = new QueryWrapper<>();
        userQueryWrapper.eq("username", username);
        User user = userMapper.selectOne(userQueryWrapper);
        UserContext.saveUser(user);

        return true; // 放行
    }

    // 请求结束后清理 ThreadLocal，防止内存泄漏
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        UserContext.remove();
    }
}
