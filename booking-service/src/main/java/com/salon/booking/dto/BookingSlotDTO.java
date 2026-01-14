package com.salon.booking.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class BookingSlotDTO {

    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
