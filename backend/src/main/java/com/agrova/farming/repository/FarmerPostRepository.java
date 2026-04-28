package com.agrova.farming.repository;

import com.agrova.farming.model.FarmerPost;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface FarmerPostRepository extends JpaRepository<FarmerPost, Long> {
    @Query("select p from FarmerPost p join fetch p.user where p.user.id = :userId order by p.createdAt desc")
    List<FarmerPost> findByUserIdOrderByCreatedAtDesc(Long userId);

    @Query("select p from FarmerPost p join fetch p.user order by p.createdAt desc")
    List<FarmerPost> findAllByOrderByCreatedAtDesc();
}
