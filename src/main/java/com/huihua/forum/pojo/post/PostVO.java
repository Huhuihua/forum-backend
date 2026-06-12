package com.huihua.forum.pojo.post;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PostVO {
    private Long id;
    private String title;
    private String content;
    private String nickname;
    private LocalDateTime createTime;
}
