package com.ayman.aifashionstylist.repository;

import com.ayman.aifashionstylist.entity.Outfit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OutfitRepository extends JpaRepository<Outfit, Long> {

    List<Outfit> findByUserId(Long userId);

    Optional<Outfit> findByIdAndUserId(Long id, Long userId);
}