package org.example.samrky.TransactionService;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
    @RequestMapping("/api/v1/transaction")
public class TransactionController {
    private final TransactionService transactionService;

    // Create a new transaction (called by ESP32)
    @PostMapping("/create")
    public ResponseEntity<TransactionResDto> createTransaction(
            @RequestBody TransactionReqDto request) {

        TransactionResDto response =
                transactionService.createTransaction(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
