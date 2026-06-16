package com.xy.dao;


import com.xy.entity.Bill;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.List;
@Repository
public class BillDao {
    @Resource
    private JdbcTemplate jdbcTemplate;
    //新增账单
    public int addBill(Bill bill){
        String sql = "insert into bill(user_id,account_id,type,category,money,remark,bill_date) values (?,?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,bill.getUserId(),bill.getAccountId(),bill.getType(),bill.getCategory(),bill.getMoney(),bill.getRemark(),bill.getBillDate());
    }
    //用户全部账单
    public List<Bill> listByUser(Integer userId){
        String sql = "select * from bill where user_id=? order by bill_date desc,create_time desc";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Bill.class),userId);
    }
    //当月收支统计
    public BigDecimal getMonthIncome(Integer userId,String month){
        String sql = "select ifnull(sum(money),0) from bill where user_id=? and type=1 and bill_date like concat(?,'%')";
        return jdbcTemplate.queryForObject(sql,BigDecimal.class,userId,month);
    }
    public BigDecimal getMonthOut(Integer userId,String month){
        String sql = "select ifnull(sum(money),0) from bill where user_id=? and type=2 and bill_date like concat(?,'%')";
        return jdbcTemplate.queryForObject(sql,BigDecimal.class,userId,month);
    }
    //指定日期账单
    public List<Bill> getDayBill(Integer userId,String day){
        String sql = "select * from bill where user_id=? and bill_date=?";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Bill.class),userId,day);
    }
}
