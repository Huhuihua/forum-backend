package com.huihua.forum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huihua.forum.pojo.comment.Comment;
import com.huihua.forum.pojo.comment.CommentVO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Service;

@Mapper
public interface CommentMapper extends BaseMapper<Comment> {
    IPage<CommentVO> selectCommentVOPage(Page<CommentVO> commentVOParam, Long postId);
}
