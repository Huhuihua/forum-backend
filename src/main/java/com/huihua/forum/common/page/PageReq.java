package com.huihua.forum.common.page;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PageReq {
    private int current;
    private int size;
    private String input;

    public PageReq() {
        current = 1;
        size = 10;
        input = "";
    }
}
