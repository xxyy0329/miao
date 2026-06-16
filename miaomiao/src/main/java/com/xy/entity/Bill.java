package com.xy.entity;
import java.math.BigDecimal;
import java.util.Date;
public class Bill {
    private Integer id;
    private Integer userId;
    private Integer accountId;
    private Integer type; //1收入 2支出
    private String category;
    private BigDecimal money;
    private String remark;
    private String billDate;
    private Date createTime;
    //getter setter
    public Integer getId() {return id;}
    public void setId(Integer id) {this.id = id;}
    public Integer getUserId() {return userId;}
    public void setUserId(Integer userId) {this.userId = userId;}
    public Integer getAccountId() {return accountId;}
    public void setAccountId(Integer accountId) {this.accountId = accountId;}
    public Integer getType() {return type;}
    public void setType(Integer type) {this.type = type;}
    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}
    public BigDecimal getMoney() {return money;}
    public void setMoney(BigDecimal money) {this.money = money;}
    public String getRemark() {return remark;}
    public void setRemark(String remark) {this.remark = remark;}
    public String getBillDate() {return billDate;}
    public void setBillDate(String billDate) {this.billDate = billDate;}
    public Date getCreateTime() {return createTime;}
    public void setCreateTime(Date createTime) {this.createTime = createTime;}}
