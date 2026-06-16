package com.xy.entity;

import java.util.Date;
public class User {
    private Integer id;
    private String username;
    private String password;
    private Date createTime;
    private Integer totalBill;
    //getter setter
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public String getUsername() {return username;}
    public void setUsername(String username) {this.username = username;}
    public String getPassword() {return password;}
    public void setPassword(String password) {this.password = password;}
    public Date getCreateTime() {return createTime;}
    public void setCreateTime(Date createTime) {this.createTime = createTime;}
    public Integer getTotalBill() {return totalBill;}
    public void setTotalBill(Integer totalBill) {this.totalBill = totalBill;}
}