package com.bank.transfer.controller;

import com.bank.transfer.dto.TransferRequest;
import com.bank.transfer.dto.TransferResponse;
import com.bank.transfer.entity.Transfer;
import com.bank.transfer.service.TransferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transfer")
public class TransferController {

    @Autowired
    private TransferService transferService;

    /**
     * POST /transfer
     * Lakukan transfer antar rekening
     * Body: { sourceAccount, destinationAccount, amount, note }
     */
    @PostMapping
    public ResponseEntity<?> doTransfer(@RequestBody TransferRequest request) {
        try {
            TransferResponse response = transferService.transfer(request);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of("error", "Terjadi kesalahan sistem: " + e.getMessage()));
        }
    }

    /**
     * GET /transfer/history/{accountNo}
     * Ambil riwayat transfer suatu rekening (sebagai pengirim maupun penerima)
     */
    @GetMapping("/history/{accountNo}")
    public ResponseEntity<?> getHistory(@PathVariable String accountNo) {
        try {
            List<TransferResponse> history = transferService.getHistory(accountNo);
            return ResponseEntity.ok(history);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", e.getMessage()));
        }
    }
}
