package com.agrova.farming.service;

import com.agrova.farming.dto.ExpertPostDTO;
import com.agrova.farming.model.ExpertPost;
import com.agrova.farming.model.User;
import com.agrova.farming.model.UserRole;
import com.agrova.farming.repository.ExpertPostRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@Service
@Transactional
public class ExpertPostService {
    private final ExpertPostRepository expertPostRepository;

    public ExpertPostService(ExpertPostRepository expertPostRepository) {
        this.expertPostRepository = expertPostRepository;
    }

    public List<ExpertPostDTO> getAll() {
        return expertPostRepository.findAllByOrderByCreatedAtDesc().stream().map(ExpertPostDTO::from).toList();
    }

    public List<ExpertPostDTO> getByUserId(Long userId) {
        return expertPostRepository.findByUserIdOrderByCreatedAtDesc(userId).stream().map(ExpertPostDTO::from).toList();
    }

    public ExpertPostDTO create(ExpertPostDTO dto, User user) {
        ExpertPost post = new ExpertPost();
        post.setUser(user);
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        return ExpertPostDTO.from(expertPostRepository.save(post));
    }

    public void delete(Long postId, User user) {
        ExpertPost post = expertPostRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Post not found"));
        if (!post.getUser().getId().equals(user.getId()) && user.getRole() != UserRole.ADMIN) {
            throw new ResponseStatusException(FORBIDDEN, "You can delete only your own posts");
        }
        expertPostRepository.delete(post);
    }
}
