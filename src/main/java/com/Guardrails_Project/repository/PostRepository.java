package com.Guardrails_Project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Guardrails_Project.entity.AuthorType;
import com.Guardrails_Project.entity.Post;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {

    //Get all posts by author
    List<Post> findByAuthorIdAndAuthorType(Long authorId, AuthorType authorType);

}