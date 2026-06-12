package com.huihua.forum.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.huihua.forum.common.UserContext;
import com.huihua.forum.common.result.R;
import com.huihua.forum.mapper.PostMapper;
import com.huihua.forum.pojo.post.Post;
import com.huihua.forum.pojo.post.PostReq;
import com.huihua.forum.pojo.post.PostVO;
import com.huihua.forum.pojo.user.User;
import com.huihua.forum.service.PostService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PostServiceImpl extends ServiceImpl<PostMapper, Post> implements PostService {
    @Autowired
    private PostMapper postMapper;

    @Override
    public R<Post> createPost(PostReq postReq) {
        User user = UserContext.getUser();
        Post post = new Post();
        PostVO postVO = new PostVO();
        BeanUtils.copyProperties(postReq, post);
        BeanUtils.copyProperties(postReq, postVO);;
        post.setUserId(user.getUserId());
        postVO.setNickname(user.getNickname());
        post.setNickname(user.getNickname());
        postMapper.insert(post);
        return R.ok("发布帖子成功", post);
    }

    @Override
    public R<IPage<PostVO>> findPostVOPage(Page<PostVO> postVOParam, String input) {
        IPage<PostVO> iPage = postMapper.selectPostVOPage(postVOParam, input);
        return R.ok(iPage);
    }

    @Override
    public R<Post> getPostById(Long postId) {
        Post post = postMapper.selectById(postId);
        if (post == null) {
            return R.error("帖子不存在");
        }
        return R.ok(post);
    }
}
