package com.huihua.forum.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.post.Post;
import com.huihua.forum.pojo.post.PostReq;
import com.huihua.forum.pojo.post.PostVO;

public interface PostService extends IService<Post> {
    R<Post> createPost(PostReq postReq);

    R<IPage<PostVO>> findPostVOPage(Page<PostVO> postVOParam, String input);

    R<Post> getPostById(Long postId);
}
