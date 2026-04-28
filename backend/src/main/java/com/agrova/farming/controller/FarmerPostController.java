package com.agrova.farming.controller;

import com.agrova.farming.dto.FarmerPostDTO;
import com.agrova.farming.model.User;
import com.agrova.farming.service.FarmerPostService;
import com.agrova.farming.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/farmer-posts")
public class FarmerPostController {
    private final FarmerPostService farmerPostService;
    private final UserService userService;

    public FarmerPostController(FarmerPostService farmerPostService, UserService userService) {
        this.farmerPostService = farmerPostService;
        this.userService = userService;
    }

    @GetMapping
    public List<FarmerPostDTO> getAllPosts() {
        return farmerPostService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<FarmerPostDTO> getPostsByUser(@PathVariable Long userId) {
        return farmerPostService.getByUserId(userId);
    }

    @PostMapping
    public FarmerPostDTO createPost(@Valid @RequestBody FarmerPostDTO request,
                                    @RequestHeader("Authorization") String authorizationHeader) {
        User user = userService.authenticateFromBearer(authorizationHeader);
        return farmerPostService.create(request, user);
    }

    @DeleteMapping("/{postId}")
    public void deletePost(@PathVariable Long postId,
                           @RequestHeader("Authorization") String authorizationHeader) {
        User user = userService.authenticateFromBearer(authorizationHeader);
        farmerPostService.delete(postId, user);
    }
}
