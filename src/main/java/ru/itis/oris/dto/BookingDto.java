package ru.itis.oris.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Builder
@ToString
public class BookingDto {
    private String petName;
    private String petCategory;
    private Boolean isSpayed;
    private String petPassport;
    private String additionalInfo;
    private LocalDate bookingStart;
    private LocalDate bookingEnd;
}
