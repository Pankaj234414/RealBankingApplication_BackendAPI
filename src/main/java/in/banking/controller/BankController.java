package in.banking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import in.banking.dto.AccountDTO;
import in.banking.dto.FundTransferDTO;
import in.banking.dto.StatementRequestDTO;
import in.banking.entity.Transaction;
import in.banking.service.BankService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
@Validated
public class BankController {

    @Autowired
    private BankService bankService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody AccountDTO dto) {
        String response = bankService.registerAccount(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/transfer")
    public ResponseEntity<String> transfer(@Valid @RequestBody FundTransferDTO dto) {
        String response = bankService.transferFunds(dto);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/transactions/{accountNumber}")
    public ResponseEntity<List<Transaction>> getTransactions(@PathVariable String accountNumber) {
        List<Transaction> transactions = bankService.getTransactionHistory(accountNumber);
        return ResponseEntity.ok(transactions);
    }

    @PostMapping("/statement")
    public ResponseEntity<List<Transaction>> statement(@Valid @RequestBody StatementRequestDTO dto) {
        List<Transaction> statement = bankService.getStatement(dto.getAccountNumber(), dto.getMonth(), dto.getYear());
        return ResponseEntity.ok(statement);
    }
}
