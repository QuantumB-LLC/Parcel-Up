package com.parcelgh.backend.exception;

import java.time.Instant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiError {

    private final Instant timestamp;
    private final int status;
    private final String message;
    private final String path;

}
