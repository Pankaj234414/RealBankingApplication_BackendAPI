package in.banking.service;

import java.util.List;

import in.banking.dto.AccountDTO;
import in.banking.dto.FundTransferDTO;
import in.banking.entity.Transaction;

public interface BankService {
    String registerAccount(AccountDTO dto);
    
    String transferFunds(FundTransferDTO dto);
    
    List<Transaction> getTransactionHistory(String accountNumber);
    
    List<Transaction> getStatement(String accountNumber, int month, int year);
    
  
    
	
}
