package bank1;

public class Customer {
	private String bankName ;
	private String custName;
	private String accNo;
	private int amt;
	
	public Customer() {	}

	public Customer(String custName,String accNo, int amt) {
		this.custName = custName;
		this.accNo = accNo;
		this.amt = amt;
	}
	

	public void addAmt(int amt) {
		this.amt =+ amt;
	}
	
	public void subAmt(int amt) {
		this.amt =- amt;
	}
	
	public String getBankName() {
		return bankName;
	}

	public void setBankName(String bankName) {
		this.bankName = bankName;
	}

	public String getCustName() {
		return custName;
	}

	public void setCustName(String custName) {
		this.custName = custName;
	}

	public String getAccNo() {
		return accNo;
	}

	public void setAccNo(String accNo) {
		this.accNo = accNo;
	}

	public int getAmt() {
		return amt;
	}

	public void setAmt(int amt) {
		this.amt = amt;
	}

	@Override
	public String toString() {
		return custName +": " + bankName +" : " + accNo + " :" + amt ;
	}
	
	
	
}
