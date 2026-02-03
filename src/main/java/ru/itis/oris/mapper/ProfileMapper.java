package ru.itis.oris.mapper;

import ru.itis.oris.dto.ProfileDto;
import ru.itis.oris.entity.Profile;

public class ProfileMapper {
    public static ProfileDto mapToProfileDto(Profile profile) {
        return ProfileDto.builder()
                .id(profile.getId())
                .firstName(profile.getFirstName())
                .lastName(profile.getLastName())
                .birthDate(profile.getBirthDate())
                .email(profile.getEmail())
                .build();
    }

    public static Profile mapToProfile(ProfileDto profileDto, Long userId) {
        return Profile.builder()
                .id(profileDto.getId())
                .userId(userId)
                .firstName(profileDto.getFirstName())
                .lastName(profileDto.getLastName())
                .birthDate(profileDto.getBirthDate())
                .email(profileDto.getEmail())
                .build();
    }
}
