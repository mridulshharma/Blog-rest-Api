package com.exampleprojectparam.blog_rest_api.repository;

import com.exampleprojectparam.blog_rest_api.entity.Comment;
import com.exampleprojectparam.blog_rest_api.entity.Post;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostRepository extends JpaRepository<Post,Long> {
}
