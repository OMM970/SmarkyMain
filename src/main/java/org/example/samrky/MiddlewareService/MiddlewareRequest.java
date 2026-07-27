package org.example.samrky.MiddlewareService;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MiddlewareRequest {

    @NotBlank(message = "Machine ID is required")
    private String machineId;

    // Optional - Session Service can generate it
    private String sessionId;

    @NotBlank(message = "Barcode is required")
    private String barcode;

    @NotBlank(message = "Image is required")
    private String image;

    private String placeName;


    private Long timestamp;

}
