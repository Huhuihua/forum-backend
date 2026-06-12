package com.huihua.forum.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.huihua.forum.pojo.post.Post;
import com.huihua.forum.pojo.post.PostVO;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;

@Mapper
public interface PostMapper extends BaseMapper<Post> {

    IPage<PostVO> selectPostVOPage(Page<PostVO> postVOParam, String input);
}
