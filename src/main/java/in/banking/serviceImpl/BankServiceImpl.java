package in.banking.serviceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.banking.dto.AccountDTO;
import in.banking.dto.FundTransferDTO;
import in.banking.entity.Account;
import in.banking.entity.Transaction;
import in.banking.repository.AccountRepository;
import in.banking.repository.TransactionRepository;
import in.banking.service.BankService;

@Service
public class BankServiceImpl implements BankService {

    @Autowired
    private AccountRepository accountRepo;

    @Autowired
    private TransactionRepository transactionRepo;

    private String generateAccountNumber() {
        long min = 100000000000L;
        long max = 999999999999L;
        return String.valueOf(min + (long)(Math.random() * (max - min)));
    }

    @Override
    public String registerAccount(AccountDTO dto) {
        Account acc = new Account();
        BeanUtils.copyProperties(dto, acc);
        acc.setBalance(dto.getInitialDeposit());
        String accountNumber;
        do {
            accountNumber = generateAccountNumber();
        } while (accountRepo.findByAccountNumber(accountNumber).isPresent());

        acc.setAccountNumber(accountNumber);
        accountRepo.save(acc);

        return "Account created with Account Number: " + acc.getAccountNumber();
    }

    @Override
    public String transferFunds(FundTransferDTO dto) {
        Account from = accountRepo.findByAccountNumber(dto.getFromAccount())
                .orElseThrow(() -> new RuntimeException("From Account not found"));
        Account to = accountRepo.findByAccountNumber(dto.getToAccount())
                .orElseThrow(() -> new RuntimeException("To Account not found"));

        if (from.getBalance() < dto.getAmount()) {
            throw new RuntimeException("Insufficient funds");
        }

        from.setBalance(from.getBalance() - dto.getAmount());
        to.setBalance(to.getBalance() + dto.getAmount());

        accountRepo.save(from);
        accountRepo.save(to);

        Transaction debit = new Transaction();
        debit.setFromAccount(from.getAccountNumber());
        debit.setToAccount(to.getAccountNumber());
        debit.setAmount(dto.getAmount());
        debit.setDate(LocalDateTime.now());
        debit.setType("DEBIT");
        transactionRepo.save(debit);

        Transaction credit = new Transaction();
        credit.setFromAccount(from.getAccountNumber());
        credit.setToAccount(to.getAccountNumber());
        credit.setAmount(dto.getAmount());
        credit.setDate(LocalDateTime.now());
        credit.setType("CREDIT");
        transactionRepo.save(credit);

        return "Transfer successful";
    }

    @Override
    public List<Transaction> getTransactionHistory(String accountNumber) {
        accountRepo.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account number " + accountNumber + " not found"));

        return transactionRepo.findByFromAccountOrToAccount(accountNumber, accountNumber);
    }

    @Override
    public List<Transaction> getStatement(String accountNumber, int month, int year) {
        accountRepo.findByAccountNumber(accountNumber)
            .orElseThrow(() -> new RuntimeException("Account number " + accountNumber + " not found"));

        return transactionRepo.findByFromAccountOrToAccount(accountNumber, accountNumber).stream()
                .filter(t -> t.getDate().getMonthValue() == month && t.getDate().getYear() == year)
                .collect(Collectors.toList());
    }
}
