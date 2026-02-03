package ru.itis.oris.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDate;

@Getter
@Builder
@ToString
public class Booking {
    private Long id;
    private Long userId;
    private String petName;
    private String petCategory;
    private Boolean isSpayed;
    private String petPassport;
    private String additionalInfo;
    private LocalDate bookingStart;
    private LocalDate bookingEnd;
    private Long roomId;
    private Integer bookingPrice;
}
