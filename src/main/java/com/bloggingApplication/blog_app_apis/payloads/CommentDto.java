package com.bloggingApplication.blog_app_apis.payloads;

public class CommentDto {

    private int id;
    private String content;

    public CommentDto() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
