package com.globalbooking.dtos;

import lombok.Getter;
import lombok.Setter;

// start and end must be ISO timestamps with timezone, e.g. 2026-05-30T18:00:00-04:00
@Getter
@Setter
public class CreateSessionRequest {
    private String start; 
    private String end;
}
