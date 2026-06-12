package com.huihua.forum.common.result;

import lombok.Data;

@Data
public class R<T> {
    private int code;
    private String message;
    private T data;

    public static R ok(){
        R r = new R();
        r.setCode(200);
        return r;
    }

    public static <T> R<T> ok(T data){
        return ok(null, data);
    }

    public static <T> R<T> error(){
        R r = new R();
        r.setCode(500);
        return r;
    }
    public static <T> R<T> ok(String message, T data){
        R r = new R();
        r.setCode(200);
        r.setMessage(message);
        r.setData(data);
        return r;
    }
    public static <T> R<T> error(String message){
        R r = new R();
        r.setCode(500);
        r.setMessage(message);
        return r;
    }
    public static <T> R<T> error(int code, String message){
        R r = new R();
        r.setCode(code);
        r.setMessage(message);
        return r;
    }
}
