package ru.itis.oris.service.impl;

import ru.itis.oris.dto.ProfileDto;
import ru.itis.oris.entity.Profile;
import ru.itis.oris.mapper.ProfileMapper;
import ru.itis.oris.repository.impl.ProfileRepository;
import ru.itis.oris.service.ProfileService;

import java.util.Optional;

import static ru.itis.oris.mapper.ProfileMapper.mapToProfile;

public class ProfileServiceImpl implements ProfileService {
    private final ProfileRepository profileRepository;

    public ProfileServiceImpl(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public Optional<ProfileDto> findProfileByUserId(Long userId) {
        return profileRepository.findByUserId(userId)
                .map(ProfileMapper::mapToProfileDto);
    }

    @Override
    public void saveProfile(ProfileDto profileDto, Long userId) {
        Profile profile = mapToProfile(profileDto, userId);
        profileRepository.save(profile);
    }

    @Override
    public void updateProfile(ProfileDto profileDto, Long userId) {
        Profile profile = mapToProfile(profileDto, userId);
        profileRepository.update(profile);
    }

    @Override
    public void deleteProfileById(Long profileId) {
        profileRepository.deleteById(profileId);
    }
}
