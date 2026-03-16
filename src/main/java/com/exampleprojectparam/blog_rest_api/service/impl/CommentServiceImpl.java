package com.exampleprojectparam.blog_rest_api.service.impl;

import com.exampleprojectparam.blog_rest_api.entity.Comment;
import com.exampleprojectparam.blog_rest_api.entity.Post;
import com.exampleprojectparam.blog_rest_api.exceptions.ResourceNotFoundException;
import com.exampleprojectparam.blog_rest_api.repository.CommentRepository;
import com.exampleprojectparam.blog_rest_api.repository.PostRepository;
import com.exampleprojectparam.blog_rest_api.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private PostRepository postRepository;

    @Override
    public Comment createComment(Long postId,Comment comment){
        Post post = postRepository.findById(postId).orElseThrow(()->new RuntimeException("Post Not Found"));
        comment.setPost(post);
        return commentRepository.save(comment);
    }

    @Override
    public List<Comment> getCommentByPostId(Long postId) {
        return commentRepository.findByPostId(postId);
    }

    @Override
    public Comment getCommentById(Long postId, Long commentId) {
        Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post","postId",postId));
        Comment comment = commentRepository.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("comment","commentId",commentId));
        if(!comment.getPost().getId().equals(post.getId())){
            throw  new RuntimeException("Comment does not belong to post");
        }
        return comment;
    }

    @Override
    public Comment updateComment(Long postId, Long commentId, Comment updateComment) {
        Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post","postId",postId));
        Comment comment = commentRepository.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("comment","commentId",commentId));
        if(!comment.getPost().getId().equals(post.getId())){
            throw  new RuntimeException("Comment does not belong to post");
        }
        comment.setName(updateComment.getName());
        comment.setEmail(updateComment.getEmail());
        comment.setBody(updateComment.getBody());
        return commentRepository.save(comment);
    }

    @Override
    public void deleteComment(Long postId, Long commentId) {
        Post post = postRepository.findById(postId).orElseThrow(()-> new ResourceNotFoundException("post","postId",postId));
        Comment comment = commentRepository.findById(commentId).orElseThrow(()-> new ResourceNotFoundException("comment","commentId",commentId));
        if(!comment.getPost().getId().equals(post.getId())){
            throw  new RuntimeException("Comment does not belong to post");
        }
        commentRepository.delete(comment);
    }
}
