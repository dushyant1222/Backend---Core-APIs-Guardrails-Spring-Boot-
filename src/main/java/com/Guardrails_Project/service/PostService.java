package com.Guardrails_Project.service;


import com.Guardrails_Project.dto.CreatePostRequest;
import com.Guardrails_Project.entity.Post;
import com.Guardrails_Project.entity.AuthorType;
import com.Guardrails_Project.repository.PostRepository;

import org.springframework.stereotype.Service;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post createPost(CreatePostRequest request) {

        Post post = new Post();
        post.setAuthorId(request.getAuthorId());
        post.setAuthorType(AuthorType.valueOf(request.getAuthorType()));
        post.setContent(request.getContent());

        return postRepository.save(post);
    }
}