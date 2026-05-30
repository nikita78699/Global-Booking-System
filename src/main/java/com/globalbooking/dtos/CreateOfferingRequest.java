package com.globalbooking.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateOfferingRequest {
    private Long courseId;
    private String title;
    private String teacherTimezone; // e.g. "America/New_York"
}
