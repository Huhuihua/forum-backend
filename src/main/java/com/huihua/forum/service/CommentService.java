package com.huihua.forum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.comment.Comment;
import com.huihua.forum.pojo.comment.CommentReq;
import com.huihua.forum.pojo.comment.CommentVO;

public interface CommentService extends IService<Comment> {
    R<Comment> createComment(CommentReq commentReq);

    R<IPage<CommentVO>> listComment(Page<CommentVO> commentVOParam, Long postId);
}
