package com.huihua.forum.pojo.user;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data // Lombok注解：自动生成 getter, setter, toString, equals, hashCode
@TableName("user") // 指定对应的数据库表名
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID (主键)
     * type = IdType.AUTO: 对应数据库的自增策略
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long userId;

    /**
     * 用户名 (登录账号)
     * 唯一标识，用于登录
     */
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

//    /**
//     * 邮箱 (可选)
//     */
//    private String email;
//
//    /**
//     * 头像URL (可选)
//     */
//    private String avatar;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
