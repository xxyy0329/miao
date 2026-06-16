package com.xy.controller;
import com.xy.dao.UserDao;
import com.xy.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
@Controller
public class LoginController {
    @Resource
    private UserDao userDao;
    //登录页
    @GetMapping("/login")
    public String login(){
        return "login";
    }
    //注册页
    @GetMapping("/register")
    public String register(){
        return "register";
    }
    //登录提交
    @PostMapping("/doLogin")
    public String doLogin(String username,String password, Model model, HttpSession session){
        User user = userDao.findUserByUsernameAndPwd(username,password);
        if(user==null){
            model.addAttribute("msg","用户名或密码错误");
            return "login";
        }
        session.setAttribute("loginUser",user);
        return "redirect:/index";
    }
    //注册提交
    @PostMapping("/doRegister")
    public String doRegister(String username,String password,Model model){
        User u = new User();
        u.setUsername(username);
        u.setPassword(password);
        int row = userDao.addUser(u);
        if(row>0){
            return "redirect:/login";
        }
        model.addAttribute("msg","注册失败，用户名已存在");
        return "register";
    }
    //退出登录
    @GetMapping("/logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/login";
    }
}