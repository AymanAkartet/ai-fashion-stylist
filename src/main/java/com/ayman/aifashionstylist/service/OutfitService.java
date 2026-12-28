package com.ayman.aifashionstylist.service;

import com.ayman.aifashionstylist.dto.OutfitApiResponse;
import com.ayman.aifashionstylist.entity.Outfit;
import com.ayman.aifashionstylist.entity.User;
import com.ayman.aifashionstylist.repository.OutfitRepository;
import com.ayman.aifashionstylist.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class OutfitService {

    private final OutfitRepository outfitRepository;
    private final UserRepository userRepository;

    public OutfitService(
            OutfitRepository outfitRepository,
            UserRepository userRepository) {
        this.outfitRepository = outfitRepository;
        this.userRepository = userRepository;
    }

    public OutfitApiResponse createOutfit(
            String name, String description,
            String occasion, String season, Long userId) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Outfit name is required."
            );
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User not found."
                ));

        Outfit outfit = new Outfit();
        outfit.setName(name.trim());
        outfit.setDescription(description);
        outfit.setOccasion(occasion);
        outfit.setSeason(season);
        outfit.setUser(user);

        return toResponse(outfitRepository.save(outfit));
    }

    @Transactional(readOnly = true)
    public List<OutfitApiResponse> getUserOutfits(Long userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "User not found."
            );
        }

        return outfitRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public void deleteOutfit(Long outfitId, Long userId) {

        Outfit outfit = outfitRepository
                .findByIdAndUserId(outfitId, userId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Outfit not found."
                ));

        outfitRepository.delete(outfit);
    }

    private OutfitApiResponse toResponse(Outfit outfit) {
        return new OutfitApiResponse(
                outfit.getId(),
                outfit.getName(),
                outfit.getDescription(),
                outfit.getOccasion(),
                outfit.getSeason(),
                outfit.getCreatedAt(),
                outfit.getUser().getId()
        );
    }
}