package in.banking.dto;

public class StatementRequestDTO {
    private String accountNumber;
    private int month;
    private int year;
   
    
    public StatementRequestDTO() {
    	
    }
	public StatementRequestDTO(String accountNumber, int month, int year) {
		super();
		this.accountNumber = accountNumber;
		this.month = month;
		this.year = year;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getMonth() {
		return month;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
    
}
