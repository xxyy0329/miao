package com.xy.entity;

import java.math.BigDecimal;
public class Account {
    private Integer id;
    private Integer userId;
    private String accountName;
    private BigDecimal balance;
    //getter setter
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public Integer getUserId() {return userId;}
    public void setUserId(Integer userId) {this.userId = userId;}
    public String getAccountName() {return accountName;}
    public void setAccountName(String accountName) {this.accountName = accountName;}
    public BigDecimal getBalance() {return balance;}
    public void setBalance(BigDecimal balance) {this.balance = balance;}
}