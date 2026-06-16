package com.xy.dao;

import com.xy.entity.User;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.util.List;
@Repository
public class UserDao {
    @Resource
    private JdbcTemplate jdbcTemplate;
    //登录查询用户
    public User findUserByUsernameAndPwd(String username,String pwd){
        String sql = "select * from `user` where username=? and password=?";
        List<User> list = jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(User.class),username,pwd);
        return list.size()>0 ? list.get(0):null;
    }
    //注册用户
    public int addUser(User user){
        String sql = "insert into `user`(username,password,total_bill) values (?,?,0)";
        return jdbcTemplate.update(sql,user.getUsername(),user.getPassword());
    }
    //根据id查用户
    public User findById(Integer id){
        String sql = "select * from `user` where id=?";
        List<User> list = jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(User.class),id);
        return list.size()>0 ? list.get(0):null;
    }
}