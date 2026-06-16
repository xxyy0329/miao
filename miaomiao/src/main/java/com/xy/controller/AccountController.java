package com.xy.controller;

import com.xy.dao.AccountDao;
import com.xy.entity.Account;
import com.xy.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;

@Controller
public class AccountController {
    @Resource
    private AccountDao accountDao;
    @PostMapping("/addAccount")
    public String addAccount(HttpSession session, String accountName, BigDecimal balance){
        User loginUser = (User) session.getAttribute("loginUser");
        Account acc = new Account();
        acc.setUserId(loginUser.getId());
        acc.setAccountName(accountName);
        acc.setBalance(balance);
        accountDao.addAccount(acc);
        return "redirect:/index";
    }
}

