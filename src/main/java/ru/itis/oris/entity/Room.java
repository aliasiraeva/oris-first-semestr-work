package ru.itis.oris.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@ToString
public class Room {
    private Long id;
    private String name;
    private String terms;
}
