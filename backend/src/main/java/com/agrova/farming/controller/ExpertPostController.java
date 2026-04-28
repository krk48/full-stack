package com.agrova.farming.controller;

import com.agrova.farming.dto.ExpertPostDTO;
import com.agrova.farming.model.User;
import com.agrova.farming.service.ExpertPostService;
import com.agrova.farming.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/expert-posts")
public class ExpertPostController {
    private final ExpertPostService expertPostService;
    private final UserService userService;

    public ExpertPostController(ExpertPostService expertPostService, UserService userService) {
        this.expertPostService = expertPostService;
        this.userService = userService;
    }

    @GetMapping
    public List<ExpertPostDTO> getAllPosts() {
        return expertPostService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<ExpertPostDTO> getPostsByUser(@PathVariable Long userId) {
        return expertPostService.getByUserId(userId);
    }

    @PostMapping
    public ExpertPostDTO createPost(@Valid @RequestBody ExpertPostDTO request,
                                    @RequestHeader("Authorization") String authorizationHeader) {
        User user = userService.authenticateFromBearer(authorizationHeader);
        return expertPostService.create(request, user);
    }

    @DeleteMapping("/{postId}")
    public void deletePost(@PathVariable Long postId,
                           @RequestHeader("Authorization") String authorizationHeader) {
        User user = userService.authenticateFromBearer(authorizationHeader);
        expertPostService.delete(postId, user);
    }
}
