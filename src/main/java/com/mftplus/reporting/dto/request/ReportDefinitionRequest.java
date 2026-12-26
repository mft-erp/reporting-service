package com.mftplus.reporting.dto.request;

import com.mftplus.reporting.enums.ReportDomain;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;



public record ReportDefinitionRequest(

        @NotBlank
        @Size(max = 255)
        String name,

        @NotBlank
        @Size(max = 255)
        String code,

        @Size(max = 255)
        String description,

        @NotNull
        ReportDomain type,

        String filterSchema,

        Boolean active

){}
