package com.Guardrails_Project.controller;


import com.Guardrails_Project.dto.CreatePostRequest;
import com.Guardrails_Project.dto.CreateCommentRequest;
import com.Guardrails_Project.entity.Post;
import com.Guardrails_Project.entity.Comment;
import com.Guardrails_Project.service.PostService;
import com.Guardrails_Project.service.ViralityService;
import com.Guardrails_Project.service.CommentService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {

    private final PostService postService;
    private final CommentService commentService;
    private final ViralityService viralityService;

    public PostController(PostService postService,
                          CommentService commentService, ViralityService viralityService) {
        this.postService = postService;
        this.commentService = commentService;
        this.viralityService = viralityService;
    }

    //Create Post
    @PostMapping
    public Post createPost(@RequestBody CreatePostRequest request) {
        return postService.createPost(request);
    }

    //Add Comment
    @PostMapping("/{postId}/comments")
    public Comment addComment(@PathVariable Long postId,
                              @RequestBody CreateCommentRequest request) {
        return commentService.addComment(postId, request);
    }

    @PostMapping("/{postId}/like")
    public String likePost(@PathVariable Long postId) {
        viralityService.incrementScore(postId, 20);
        return "Post liked successfully";
    }
    
}