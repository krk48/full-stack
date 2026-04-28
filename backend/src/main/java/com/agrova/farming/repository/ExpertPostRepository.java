package com.agrova.farming.repository;

import com.agrova.farming.model.ExpertPost;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ExpertPostRepository extends JpaRepository<ExpertPost, Long> {
    @Query("select p from ExpertPost p join fetch p.user where p.user.id = :userId order by p.createdAt desc")
    List<ExpertPost> findByUserIdOrderByCreatedAtDesc(Long userId);

    @Query("select p from ExpertPost p join fetch p.user order by p.createdAt desc")
    List<ExpertPost> findAllByOrderByCreatedAtDesc();
}
