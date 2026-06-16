package com.xy.dao;

import com.xy.entity.Account;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
@Repository
public class AccountDao {
    @Resource
    private JdbcTemplate jdbcTemplate;
    //查询用户所有账户
    public List<Account> listByUserId(Integer userId){
        String sql = "select * from account where user_id=?";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Account.class),userId);
    }
    //新增账户
    public int addAccount(Account account){
        String sql = "insert into account(user_id,account_name,balance) values (?,?,?)";
        return jdbcTemplate.update(sql,account.getUserId(),account.getAccountName(),account.getBalance());
    }
    //修改余额
    public int updateBalance(Integer id,BigDecimal balance){
        String sql = "update account set balance=? where id=?";
        return jdbcTemplate.update(sql,balance,id);
    }
    //根据id查账户
    public Account findById(Integer id){
        String sql = "select * from account where id=?";
        List<Account> list = jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Account.class),id);
        return list.size()>0?list.get(0):null;
    }
}