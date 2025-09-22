package bank1;

import java.util.ArrayList;
import java.util.List;

public class Bank {
	private String bankName;
	private List<Customer> cust = new ArrayList<>();
	
	public Bank() {}
	
	public Bank(String bankName) {
		this.bankName = bankName;
	}

	public void addCustomer(Customer cust) {
		this.cust.add(cust);
	}
	
	public Customer acctSearch(String acct) {
		for(Customer b : cust) {
			if(b.getAccNo().equals(acct)) {
				return b;
			}
		}
		return null;
	}
	
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public List<Customer> getCust() {
		return cust;
	}
	public void setCust(List<Customer> cust) {
		this.cust = cust;
	}
	
	
}
