package com.exampleprojectparam.blog_rest_api.service.impl;

import com.exampleprojectparam.blog_rest_api.entity.Comment;
import com.exampleprojectparam.blog_rest_api.entity.Post;
import com.exampleprojectparam.blog_rest_api.exceptions.ResourceNotFoundException;
import com.exampleprojectparam.blog_rest_api.repository.PostRepository;
import com.exampleprojectparam.blog_rest_api.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;

    @Override
    public List<Post> getAllPosts(){
        return postRepository.findAll();
    }

    @Override
    public Post getPostById(Long id){
        Post post = postRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("post","id",id));
        return post;
    }

    @Override
    public Post createPost(Post post){
        return postRepository.save(post);
    }

    @Override
    public Post updatePost(Long id,Post postUpdate){
        Post post = postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("post","id",id));
        post.setTitle(postUpdate.getTitle());
        post.setDescription(postUpdate.getDescription());
        post.setContent(postUpdate.getContent());
        return postRepository.save(post);
    }

    @Override
    public void deletePost(Long id){
        Post post = postRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("post","id",id));
        postRepository.delete(post);
    }
}
