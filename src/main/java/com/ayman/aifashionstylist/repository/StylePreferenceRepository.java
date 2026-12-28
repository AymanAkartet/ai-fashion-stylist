
package com.ayman.aifashionstylist.repository;

import com.ayman.aifashionstylist.entity.StylePreference;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StylePreferenceRepository
        extends JpaRepository<StylePreference, Long> {

    Optional<StylePreference> findByUserId(Long userId);

    boolean existsByUserId(Long userId);
}
