package com.xy.controller;
import com.xy.dao.AccountDao;
import com.xy.dao.BillDao;
import com.xy.entity.Account;
import com.xy.entity.Bill;
import com.xy.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
@Controller
public class BillController {
    @Resource
    private BillDao billDao;
    @Resource
    private AccountDao accountDao;
    //首页记账
    @GetMapping("/index")
    public String index(HttpSession session, Model model){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser==null) return "redirect:/login";
        Integer userId = loginUser.getId();
        String nowMonth = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        //本月收支
        BigDecimal income = billDao.getMonthIncome(userId,nowMonth);
        BigDecimal out = billDao.getMonthOut(userId,nowMonth);
        BigDecimal remain = income.subtract(out);
        //总资产
        List<Account> accountList = accountDao.listByUserId(userId);
        BigDecimal totalAsset = BigDecimal.ZERO;
        for(Account a:accountList){
            totalAsset = totalAsset.add(a.getBalance());
        }
        //最近交易
        List<Bill> billList = billDao.listByUser(userId);
        model.addAttribute("income",income);
        model.addAttribute("out",out);
        model.addAttribute("remain",remain);
        model.addAttribute("totalAsset",totalAsset);
        model.addAttribute("accountList",accountList);
        model.addAttribute("billList",billList.size()>6?billList.subList(0,6):billList);
        return "index";
    }
    //保存账单
    @PostMapping("/addBill")
    public String addBill(HttpSession session, Bill bill){
        User loginUser = (User) session.getAttribute("loginUser");
        bill.setUserId(loginUser.getId());
        bill.setBillDate(LocalDate.now().toString());
        billDao.addBill(bill);
        //更新账户余额
        Account acc = accountDao.findById(bill.getAccountId());
        BigDecimal newBalance;
        if(bill.getType()==1){
            newBalance = acc.getBalance().add(bill.getMoney());
        }else{
            newBalance = acc.getBalance().subtract(bill.getMoney());
        }
        accountDao.updateBalance(acc.getId(),newBalance);
        return "redirect:/index";
    }
    //全部交易记录
    @GetMapping("/billList")
    public String billList(HttpSession session,Model model){
        User loginUser = (User) session.getAttribute("loginUser");
        List<Bill> list = billDao.listByUser(loginUser.getId());
        model.addAttribute("billList",list);
        return "billList";
    }
    //收支日历
    @GetMapping("/calendar")
    public String calendar(HttpSession session,Model model){
        User loginUser = (User) session.getAttribute("loginUser");
        String nowDate = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM"));
        model.addAttribute("nowMonth",nowDate);
        //3号测试数据
        List<Bill> day3 = billDao.getDayBill(loginUser.getId(),"2026-01-03");
        BigDecimal day3In = BigDecimal.ZERO;
        BigDecimal day3Out = BigDecimal.ZERO;
        for(Bill b:day3){
            if(b.getType()==1) day3In = day3In.add(b.getMoney());
            else day3Out = day3Out.add(b.getMoney());
        }
        model.addAttribute("day3In",day3In);
        model.addAttribute("day3Out",day3Out);
        return "calendar";
    }
}