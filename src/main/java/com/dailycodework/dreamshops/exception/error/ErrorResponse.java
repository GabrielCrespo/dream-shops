package com.dailycodework.dreamshops.exception.error;

import java.time.Instant;

public record ErrorResponse(String error,
                            Integer status,
                            String message,
                            String path,
                            Instant instant) {
}
