package org.example.samrky.TransactionService;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionReqDto {
    @NotBlank(message = "Machine ID is required")
    private String machineId;

    @NotBlank(message = "Barcode is required")
    private String barcode;

    @NotBlank(message = "Image path is required")
    private String imagePath;

    @NotBlank(message = "YOLO prediction is required")
    private String yoloPrediction;

    private String sessionId;

}
