package com.xy.controller;

import com.xy.dao.AccountDao;
import com.xy.dao.BillDao;
import com.xy.entity.Account;
import com.xy.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;
import java.util.List;
@Controller
public class UserController {
    @Resource
    private AccountDao accountDao;
    @GetMapping("/userCenter")
    public String userCenter(HttpSession session, Model model){
        User loginUser = (User) session.getAttribute("loginUser");
        if(loginUser==null) return "redirect:/login";
        Integer userId = loginUser.getId();
        List<Account> accList = accountDao.listByUserId(userId);
        BigDecimal total = BigDecimal.ZERO;
        for(Account a:accList) total = total.add(a.getBalance());
        model.addAttribute("user",loginUser);
        model.addAttribute("accountList",accList);
        model.addAttribute("totalAsset",total);
        //等级判断
        Integer billNum = loginUser.getTotalBill();
        String level = "橘猫Lv.3（已解锁记账大师称号）";
        String tip = "累计记账30笔可升级为布偶猫Lv.4";
        model.addAttribute("level",level);
        model.addAttribute("tip",tip);
        return "userCenter";
    }
}