package com.Guardrails_Project.service;

import com.Guardrails_Project.dto.CreateCommentRequest;
import com.Guardrails_Project.entity.Comment;
import com.Guardrails_Project.entity.AuthorType;
import com.Guardrails_Project.repository.CommentRepository;
import com.Guardrails_Project.repository.PostRepository;

import org.springframework.stereotype.Service;

@Service
public class CommentService {

	private final ViralityService viralityService;
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final GuardrailService guardrailService;
    private final NotificationService notificationService;
    
    public CommentService(CommentRepository commentRepository,
            PostRepository postRepository,
            ViralityService viralityService, GuardrailService guardrailService, NotificationService notificationService) {
this.commentRepository = commentRepository;
this.postRepository = postRepository;
this.viralityService = viralityService;
this.guardrailService = guardrailService;
this.notificationService = notificationService;
}

    public Comment addComment(Long postId, CreateCommentRequest request) {

        postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        boolean isBot = request.getAuthorType().equals("BOT");

        //VERTICAL CAP
        if (request.getDepthLevel() > 20) {
            throw new RuntimeException("Depth limit exceeded (max 20)");
        }

        if (isBot) {

            //HORIZONTAL CAP
            boolean allowed = guardrailService.checkAndIncrementBotCount(postId);
            if (!allowed) {
                throw new RuntimeException("Bot limit exceeded (100)");
            }

            //COOLDOWN CAP
            boolean cooldownOk = guardrailService.checkCooldown(
                    request.getAuthorId(),
                    1L //dummy userId for now
            );

            if (!cooldownOk) {
                throw new RuntimeException("Cooldown active (10 min)");
            }
        }

        Comment comment = new Comment();
        comment.setPostId(postId);
        comment.setAuthorId(request.getAuthorId());
        comment.setAuthorType(AuthorType.valueOf(request.getAuthorType()));
        comment.setContent(request.getContent());
        comment.setDepthLevel(request.getDepthLevel());

        Comment saved = commentRepository.save(comment);
        
        Long postOwnerId = 1L;

        if (isBot) {
            notificationService.handleNotification(
                postOwnerId,
                "Bot " + request.getAuthorId() + " replied to your post"
            );
        }

        //Virality
        if (isBot) {
            viralityService.incrementScore(postId, 1);
        } else {
            viralityService.incrementScore(postId, 50);
        }

        return saved;
    }
}