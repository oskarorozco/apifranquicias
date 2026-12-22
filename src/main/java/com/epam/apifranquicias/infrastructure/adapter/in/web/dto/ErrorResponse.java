package com.epam.apifranquicias.infrastructure.adapter.in.web.dto;

import java.time.LocalDateTime;

public record ErrorResponse(
        int status,
        String error,
        String mensaje,
        LocalDateTime timestamp
) {}
