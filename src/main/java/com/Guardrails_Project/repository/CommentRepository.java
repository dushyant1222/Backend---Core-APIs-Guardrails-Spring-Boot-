package com.Guardrails_Project.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Guardrails_Project.entity.AuthorType;
import com.Guardrails_Project.entity.Comment;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {

    List<Comment> findByPostId(Long postId);

    List<Comment> findByAuthorIdAndAuthorType(Long authorId, AuthorType authorType);

    Comment findTopByPostIdOrderByDepthLevelDesc(Long postId);
    
    long countByPostId(Long postId);
    
    long countByPostIdAndAuthorType(Long postId, AuthorType authorType);
}