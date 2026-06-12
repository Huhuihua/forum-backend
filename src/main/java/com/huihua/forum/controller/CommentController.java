package com.huihua.forum.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.comment.Comment;
import com.huihua.forum.pojo.comment.CommentReq;
import com.huihua.forum.pojo.comment.CommentVO;
import com.huihua.forum.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @PostMapping("/createComment")
    public R<Comment> createComment(@RequestBody CommentReq commentReq) {
        return commentService.createComment(commentReq);
    }

    @GetMapping("/listComment/{postId}/{current}/{size}")
    public R<IPage<CommentVO>> listComment(@PathVariable Long postId,
                                           @PathVariable int current,
                                           @PathVariable int size) {
        Page<CommentVO> commentVOParam = new Page<>(current, size);
        return commentService.listComment(commentVOParam, postId);
    }
}
