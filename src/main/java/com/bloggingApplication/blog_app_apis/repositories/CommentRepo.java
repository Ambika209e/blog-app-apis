package com.bloggingApplication.blog_app_apis.repositories;

import com.bloggingApplication.blog_app_apis.entities.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CommentRepo extends JpaRepository<Comment,Integer> {

}
