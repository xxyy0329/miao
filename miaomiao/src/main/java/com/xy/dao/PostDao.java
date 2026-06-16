package com.xy.dao;


import com.xy.entity.Post;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.util.List;
@Repository
public class PostDao {
    @Resource
    private JdbcTemplate jdbcTemplate;
    //查询所有帖子，关联用户名
    public List<Post> listAllPost(){
        String sql = "select p.*,u.username userName from post p left join `user` u on p.user_id=u.id order by p.create_time desc";
        return jdbcTemplate.query(sql,new BeanPropertyRowMapper<>(Post.class));
    }
    //新增帖子
    public int addPost(Post post){
        String sql = "insert into post(user_id,title,content) values (?,?,?)";
        return jdbcTemplate.update(sql,post.getUserId(),post.getTitle(),post.getContent());
    }
    //浏览量+1
    public int addView(Integer id){
        String sql = "update post set view_count=view_count+1 where id=?";
        return jdbcTemplate.update(sql,id);
    }
    //点赞
    public int addLike(Integer id){
        String sql = "update post set like_count=like_count+1 where id=?";
        return jdbcTemplate.update(sql,id);
    }
}
