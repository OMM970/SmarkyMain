package org.example.samrky.MiddlewareService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/gateway")
public class MiddlewareController {
    private final MiddlewareService middlewareService;

    @PostMapping("/receive")
    public ResponseEntity<MiddlewareResponse> receiveData(
            @Valid @RequestBody MiddlewareRequest request){

        MiddlewareResponse response =
                middlewareService.receiveData(request);

        return ResponseEntity.ok(response);
    }
}
