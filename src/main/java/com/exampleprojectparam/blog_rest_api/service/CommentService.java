package com.exampleprojectparam.blog_rest_api.service;

import com.exampleprojectparam.blog_rest_api.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment createComment(Long postId,Comment comment);
    List<Comment> getCommentByPostId(Long postId);
    Comment getCommentById(Long postId,Long commentId);
    Comment updateComment(Long postId,Long commentId,Comment up);
    void deleteComment(Long postId,Long commentId);
}
