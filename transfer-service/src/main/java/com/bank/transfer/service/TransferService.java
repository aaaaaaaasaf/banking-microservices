package com.bank.transfer.service;

import com.bank.transfer.dto.TransferRequest;
import com.bank.transfer.dto.TransferResponse;
import com.bank.transfer.entity.Account;
import com.bank.transfer.entity.Transfer;
import com.bank.transfer.repository.AccountRepository;
import com.bank.transfer.repository.TransferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransferService {

    private final AccountRepository accountRepository;
    private final TransferRepository transferRepository;

    public TransferService(AccountRepository accountRepository,
                           TransferRepository transferRepository) {
        this.accountRepository = accountRepository;
        this.transferRepository = transferRepository;
    }

    @Transactional
    public TransferResponse transfer(TransferRequest request) {

        // 1. Validasi rekening sama
        if (request.getSourceAccount().equals(request.getDestinationAccount())) {
            throw new IllegalArgumentException("Rekening sumber dan tujuan tidak boleh sama");
        }

        // 2. Validasi amount
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Jumlah transfer harus lebih dari 0");
        }

        // 3. Ambil account source
        Account source = accountRepository.findByAccountNo(request.getSourceAccount())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Rekening sumber tidak ditemukan: " + request.getSourceAccount()));

        // 4. Ambil account destination
        Account destination = accountRepository.findByAccountNo(request.getDestinationAccount())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Rekening tujuan tidak ditemukan: " + request.getDestinationAccount()));

        // 5. Cek saldo
        if (source.getBalance().compareTo(request.getAmount()) < 0) {
            throw new IllegalArgumentException("Saldo tidak mencukupi. Saldo: " + source.getBalance());
        }

        // 6. Update saldo
        accountRepository.debitBalance(request.getSourceAccount(), request.getAmount());
        accountRepository.creditBalance(request.getDestinationAccount(), request.getAmount());

        // 7. Simpan transfer history
        Transfer transfer = new Transfer();
        transfer.setSourceAccount(request.getSourceAccount());
        transfer.setDestinationAccount(request.getDestinationAccount());
        transfer.setAmount(request.getAmount());
        transfer.setNote(request.getNote());

        Transfer saved = transferRepository.save(transfer);

        return new TransferResponse(
                saved.getId(),
                saved.getSourceAccount(),
                saved.getDestinationAccount(),
                saved.getAmount(),
                saved.getNote(),
                "Transfer berhasil",
                LocalDateTime.now()
        );
    }

    public List<TransferResponse> getHistory(String accountNo) {

        accountRepository.findByAccountNo(accountNo)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Rekening tidak ditemukan: " + accountNo));

        return transferRepository.findAllByAccountNo(accountNo)
                .stream()
                .map(t -> new TransferResponse(
                        t.getId(),
                        t.getSourceAccount(),
                        t.getDestinationAccount(),
                        t.getAmount(),
                        t.getNote(),
                        "SUCCESS",
                        t.getCreatedAt()
                ))
                .toList();
    }
}