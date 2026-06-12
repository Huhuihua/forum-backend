package com.huihua.forum.pojo.comment;

import lombok.Data;

@Data
public class CommentReq {
    private Long postId;
    private Long parentId;
    private String content;
}
