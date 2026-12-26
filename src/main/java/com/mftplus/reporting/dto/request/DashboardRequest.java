package com.mftplus.reporting.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record DashboardRequest(
        @NotBlank
        @Size(max = 255)
        String name,

        @NotNull
        UUID ownerUserId,

        Boolean active
){}
