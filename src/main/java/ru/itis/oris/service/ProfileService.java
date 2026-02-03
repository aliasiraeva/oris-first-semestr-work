package ru.itis.oris.service;

import ru.itis.oris.dto.ProfileDto;

import java.util.Optional;

public interface ProfileService {
    Optional<ProfileDto> findProfileByUserId(Long userId);
    void saveProfile(ProfileDto profileDto, Long userId);
    void updateProfile(ProfileDto profileDto, Long userId);
    void deleteProfileById(Long profileId);


}
