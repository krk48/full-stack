package com.agrova.farming.service;

import com.agrova.farming.dto.FarmerPostDTO;
import com.agrova.farming.model.FarmerPost;
import com.agrova.farming.model.User;
import com.agrova.farming.model.UserRole;
import com.agrova.farming.repository.FarmerPostRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import static org.springframework.http.HttpStatus.*;

@Service
@Transactional
public class FarmerPostService {
    private final FarmerPostRepository farmerPostRepository;

    public FarmerPostService(FarmerPostRepository farmerPostRepository) {
        this.farmerPostRepository = farmerPostRepository;
    }

    public List<FarmerPostDTO> getAll() {
        return farmerPostRepository.findAllByOrderByCreatedAtDesc().stream().map(FarmerPostDTO::from).toList();
    }

    public List<FarmerPostDTO> getByUserId(Long userId) {
        return farmerPostRepository.findByUserIdOrderByCreatedAtDesc(userId).stream().map(FarmerPostDTO::from).toList();
    }

    public FarmerPostDTO create(FarmerPostDTO dto, User user) {
        FarmerPost post = new FarmerPost();
        post.setUser(user);
        post.setImageData(dto.getImageData());
        post.setCaption(dto.getCaption());
        return FarmerPostDTO.from(farmerPostRepository.save(post));
    }

    public void delete(Long postId, User user) {
        FarmerPost post = farmerPostRepository.findById(postId)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Post not found"));
        if (!post.getUser().getId().equals(user.getId()) && user.getRole() != UserRole.ADMIN) {
            throw new ResponseStatusException(FORBIDDEN, "You can delete only your own posts");
        }
        farmerPostRepository.delete(post);
    }
}
