package com.bank.inquiry.controller;

import com.bank.inquiry.entity.Account;
import com.bank.inquiry.service.InquiryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private InquiryService accountService;

    @PostMapping
    public Account create(@RequestBody Account account) {
        return accountService.create(account);
    }

    @GetMapping("/{accountNo}")
    public Account getByAccountNo(@PathVariable String accountNo) {
        return accountService.getByAccountNo(accountNo);
    }
}
