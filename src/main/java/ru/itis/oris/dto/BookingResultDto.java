package ru.itis.oris.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BookingResultDto {
    private Boolean isSuccessful;
    private Long roomId;
    private String roomName;
    private Integer price;
}
