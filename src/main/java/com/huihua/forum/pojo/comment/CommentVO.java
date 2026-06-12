package com.huihua.forum.pojo.comment;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CommentVO {
    private Long id;

    private String nickname;

    private String content;

    private LocalDateTime createTime;

    /**
     * 父评论ID，0表示顶级评论
     */
    private Long parentId;

    /**
     * 被回复人的昵称（仅回复评论时有值）
     */
    private String replyToNickname;
}
