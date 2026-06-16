package com.xy.entity;


import java.util.Date;
public class Post {
    private Integer id;
    private Integer userId;
    private String title;
    private String content;
    private Integer viewCount;
    private Integer likeCount;
    private Date createTime;
    private String userName; //关联用户名
    //getter setter
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public Integer getUserId() {return userId;}
    public void setUserId(Integer userId) {this.userId = userId;}
    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}
    public String getContent() {return content;}
    public void setContent(String content) {this.content = content;}
    public Integer getViewCount() {return viewCount;}
    public void setViewCount(Integer viewCount) {this.viewCount = viewCount;}
    public Integer getLikeCount() {return likeCount;}
    public void setLikeCount(Integer likeCount) {this.likeCount = likeCount;}
    public Date getCreateTime() {return createTime;}
    public void setCreateTime(Date createTime) {this.createTime = createTime;}
    public String getUserName() {return userName;}
    public void setUserName(String userName) {this.userName = userName;}
}