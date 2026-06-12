package com.huihua.forum.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huihua.forum.common.UserContext;
import com.huihua.forum.common.result.R;
import com.huihua.forum.mapper.CommentMapper;
import com.huihua.forum.pojo.comment.Comment;
import com.huihua.forum.pojo.comment.CommentReq;
import com.huihua.forum.pojo.comment.CommentVO;
import com.huihua.forum.pojo.user.User;
import com.huihua.forum.service.CommentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements CommentService {
    @Autowired
    private CommentMapper commentMapper;

    @Override
    public R<Comment> createComment(CommentReq commentReq) {
        User user = UserContext.getUser();
        if(commentReq.getParentId() == null){
            commentReq.setParentId(0L);
        }
        Comment comment = new Comment();
        comment.setPostId(commentReq.getPostId());
        comment.setParentId(commentReq.getParentId());
        comment.setContent(commentReq.getContent());
        comment.setUserId(user.getUserId());
        comment.setNickname(user.getNickname());

        CommentVO commentVO = new CommentVO();
        BeanUtils.copyProperties(comment, commentVO);
        commentMapper.insert(comment);
        return R.ok("评论成功！", comment);
    }

    @Override
    public R<IPage<CommentVO>> listComment(Page<CommentVO> commentVOParam, Long postId) {
        IPage<CommentVO> iPage = commentMapper.selectCommentVOPage(commentVOParam, postId);
        // 填充被回复人的昵称
        for (CommentVO vo : iPage.getRecords()) {
            if (vo.getParentId() != null && vo.getParentId() > 0) {
                Comment parentComment = commentMapper.selectById(vo.getParentId());
                if (parentComment != null) {
                    vo.setReplyToNickname(parentComment.getNickname());
                }
            }
        }
        return R.ok(iPage);
    }

}
