package com.example.blog_app;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class BlogRepository {
    private final JdbcClient jdbcClient;

  public BlogRepository(JdbcClient jdbcClient) {
    this.jdbcClient = jdbcClient;
  }

  public List<Blog> findAll(){
    return jdbcClient.sql("SELECT id,title, name, notes FROM blog")
        .query(Blog.class)
        .list();
  }

  public void save(Blog blog){
    jdbcClient.sql("INSERT INTO blog (title,name,notes) VALUES (:title,:name,:notes)")
    .param("title",blog.getTitle())
    .param("name",blog.getName())
    .param("notes",blog.getNotes())
    .update();
  }

  public Optional<Blog> findById(Long id){
    return jdbcClient.sql("SELECT id,title,name ,notes FROM blog WHERE id=:id")
     .param("id",id)
     .query(Blog.class)
     .optional();
  }
}
