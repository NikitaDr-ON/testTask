package com.convenientSoftware.testTask.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class XlsxDto {
    @Schema(description = "Path", example = "C:\\someFile")
    private String path;
    @Schema(description = "N minimal number", example = "5")
    private Integer nMinimalNumber;
}
