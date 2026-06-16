package com.xy.controller;

import com.xy.dao.PostDao;
import com.xy.entity.Post;
import com.xy.entity.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import javax.annotation.Resource;
import javax.servlet.http.HttpSession;
import java.util.List;
@Controller
public class ForumController {
    @Resource
    private PostDao postDao;
    //论坛首页
    @GetMapping("/forum")
    public String forum(HttpSession session, Model model){
        if(session.getAttribute("loginUser")==null) return "redirect:/login";
        List<Post> postList = postDao.listAllPost();
        model.addAttribute("postList",postList);
        return "forum";
    }
    //发布帖子
    @PostMapping("/addPost")
    public String addPost(HttpSession session,String title,String content){
        User user = (User) session.getAttribute("loginUser");
        Post p = new Post();
        p.setUserId(user.getId());
        p.setTitle(title);
        p.setContent(content);
        postDao.addPost(p);
        return "redirect:/forum";
    }
    //浏览帖子
    @GetMapping("/viewPost")
    public String viewPost(@RequestParam Integer id){
        postDao.addView(id);
        return "redirect:/forum";
    }
    //点赞
    @GetMapping("/likePost")
    public String likePost(@RequestParam Integer id){
        postDao.addLike(id);
        return "redirect:/forum";
    }
}