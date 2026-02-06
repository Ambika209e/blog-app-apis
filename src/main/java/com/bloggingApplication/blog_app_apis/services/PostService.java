package com.bloggingApplication.blog_app_apis.services;

import com.bloggingApplication.blog_app_apis.entities.Post;
import com.bloggingApplication.blog_app_apis.payloads.PostDto;
import com.bloggingApplication.blog_app_apis.payloads.PostResponse;

import java.util.List;

public interface PostService {

    //create
    PostDto createPost(PostDto postDto,Integer userId,Integer categoryId);
    //update
    PostDto updatePost(PostDto postDto,Integer postID);
    //getAll
    PostResponse getAllPost(Integer pageNumber, Integer pageSize,String sortBy,String sortDir);

    //get
    PostDto getPostById(Integer postId);
    //delete
    void deletePost(Integer postId);

    // get all post by category
    List<PostDto> getPostsByCategory(Integer categoryId);

    // get all post by user
    List<PostDto> getPostsByUser(Integer userId);

    //search posts
    List<PostDto> searchPosts(String keyword);

}
