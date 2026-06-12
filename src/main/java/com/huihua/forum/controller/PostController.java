package com.huihua.forum.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huihua.forum.common.page.PageReq;
import com.huihua.forum.common.result.R;
import com.huihua.forum.pojo.post.Post;
import com.huihua.forum.pojo.post.PostReq;
import com.huihua.forum.pojo.post.PostVO;
import com.huihua.forum.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/post")
public class PostController {
    @Autowired
    private PostService postService;
    @PostMapping("/createPost")
    public R<Post> createPost(@RequestBody PostReq postReq) {
        return postService.createPost(postReq);
    }

    @PostMapping("/listPost")
    public R<IPage<PostVO>> listPost(@RequestBody PageReq pageReq) {
        Page<PostVO> postVOParam = new Page<>(pageReq.getCurrent(), pageReq.getSize());
        return postService.findPostVOPage(postVOParam, pageReq.getInput());
    }

    @GetMapping("/{postId}")
    public R<Post> getPostById(@PathVariable Long postId) {
        return postService.getPostById(postId);
    }
}
