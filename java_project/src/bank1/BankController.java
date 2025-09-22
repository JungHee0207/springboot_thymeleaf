package bank1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class BankController {
	private List<Bank> bk = new ArrayList<>();
	private Customer cu = new Customer();
	private String location = "C:\\web_0826_ljh\\memo\\";
	
	public void addBank() {
		bk.add(new Bank("우리은행"));
		bk.add(new Bank("신한은행"));
	}
	
	public void addCustomer() {
		bk.get(0).addCustomer(new Customer("홍길동","1001",10000));
		bk.get(0).addCustomer(new Customer("이순신","1002",20000));
		bk.get(0).addCustomer(new Customer("짱구","1003",30000));
		bk.get(0).addCustomer(new Customer("이순신","2001",50000));
		bk.get(0).addCustomer(new Customer("짱아","2002",100000));
	}
	
	public void saveMoney(Scanner scan) {
		// 계좌 입금
		// 은행 조회
		int bkCd = BankSearch(scan);
		if(bkCd == -1) {
			return;
		}
		
		System.out.println("계좌번호를 입력 하세요");
		String acct = scan.next();
		
		Customer cu = bk.get(bkCd).acctSearch(acct);
		
		if(cu == null) {
			System.out.println("계좌번호를 찾을수 없습니다.");
			return;
		}
		
		System.out.println("입금 금액을 입력 하세요");
		int amt = scan.nextInt();
		
		int sum = amt + cu.getAmt();
		
		cu.addAmt(amt);
		// 잔액 보여주기
		String str = "입금 : " + amt + "원 현재 잔액 : " + sum + "원";
		System.out.println("-- 입금내역 --");
		System.out.println(str);
		
		// file write
		String fileName = bk.get(bkCd).getBankName()+"_" + cu.getCustName()+"_" + cu.getAccNo()+ ".txt";
		fileWrite(fileName, str);
		
		System.out.println("입금이 완료 되었습니다.");
		
	}
	
	
	public void minusMoney(Scanner scan) {
		// TODO Auto-generated method stub
		int bkCd = BankSearch(scan);
		if(bkCd == -1) {
			return;
		}
		
		System.out.println("계좌번호를 입력 하세요");
		String acct = scan.next();
		
		Customer cu = bk.get(bkCd).acctSearch(acct);
		
		if(cu == null) {
			System.out.println("계좌번호를 찾을수 없습니다.");
			return;
		}
		
		System.out.println("출금 금액을 입력 하세요");
		int amt = scan.nextInt();
		
		int sum =cu.getAmt()-amt;
		
		if(sum <0) {
			System.out.println("잔액이 모자랍니다.");
			return;
		}
		cu.subAmt(amt);
		// 잔액 보여주기
		String str = "출금금액 : " + amt + "원 현재 잔액 : " + sum + "원";
		System.out.println("-- 송금내역 --");
		System.out.println(str);
		
		// file write
		String fileName = bk.get(bkCd).getBankName()+"_" + cu.getCustName()+"_" + cu.getAccNo()+ ".txt";
		fileWrite(fileName, str);
		
		System.out.println("출금이 완료 되었습니다.");
	}

	public void remittance(Scanner scan) {
		// 타계좌 송금
		int bkCd = BankSearch(scan);
		if(bkCd == -1) {
			return;
		}
		
		System.out.println("송금 계좌번호를 입력 하세요");
		String acct = scan.next();
		
		Customer cu = bk.get(bkCd).acctSearch(acct);
		
		if(cu == null) {
			System.out.println("송금계좌번호를 찾을수 없습니다.");
			return;
		}
		
		System.out.println("송금할 금액을 입력 하세요");
		int amt = scan.nextInt();
		
		int sum =cu.getAmt()-amt;
		
		if(sum <0) {
			System.out.println("잔액이 모자랍니다.");
			return;
		}
		cu.subAmt(amt);
		
		System.out.println("송금 받을 은행을 선택 하세요");
		int bkCd1 = BankSearch(scan);
		if(bkCd1 == -1) {
			return;
		}
		System.out.println("송금 받을 계좌번호를 입력 하세요");
		String acct1 = scan.next();
		
		Customer cu1 = bk.get(bkCd1).acctSearch(acct1);
		System.out.println("amt ="+ amt+ "cu1.getAmt():"+ cu1.getAmt());
		
		int sum1 = cu1.getAmt() + amt;
		
		cu1.addAmt(amt);
		
		// 잔액 보여주기
		String str = "송금->"+cu1.getCustName() +" : " + amt + "원 현재 잔액 : " + sum + "원";
		System.out.println("-- 송금내역 --");
		System.out.println(str);
		
		// file write
		String fileName = bk.get(bkCd).getBankName()+"_" + cu.getCustName()+"_" + cu.getAccNo()+ ".txt";
		fileWrite(fileName, str);
		
		String str1 = "입금<-"+cu.getCustName()+" : " + amt + "원 현재 잔액 : " + sum1 + "원";
		String fileName1 = bk.get(bkCd1).getBankName()+"_" + cu1.getCustName()+"_" + cu1.getAccNo()+ ".txt";
		fileWrite(fileName1, str1);
		
		System.out.println("출금이 완료 되었습니다.");
	}

	public void search(Scanner scan) {
		int bkCd = BankSearch(scan);
		if(bkCd == -1) {
			return;
		}
		
		System.out.println("조회 계좌번호를 입력 하세요");
		String acct = scan.next();
		
		Customer cu = bk.get(bkCd).acctSearch(acct);
		
		if(cu == null) {
			System.out.println("조회계좌번호를 찾을수 없습니다.");
			return;
		}
		
		try {
			final String FILENAME = bk.get(bkCd).getBankName()+"_" + cu.getCustName()+"_" + cu.getAccNo()+ ".txt";
			BufferedReader br = new BufferedReader(
										new FileReader(location +FILENAME));
			
			while(true) {
				String line = br.readLine();
				if(line == null) {
					break;
				}
				System.out.println(line);
				
			}
			br.close();
		}catch(Exception e) {
			
		}
		
	}

	// 은행 조회
	public int BankSearch(Scanner scan) {
		int i = 1;
		for(Bank b : bk) {
			System.out.println(i+"."+b.getBankName());
		}
		
		System.out.println("은행을 선택하세요");
		int bankCd = scan.nextInt();
		if((bankCd-1) < 0|| (bankCd-1)>=bk.size()) {
			System.out.println("은행을 잘못 선택 했습니다.");
			return -1;
		}
		
		return bankCd-1;
		
	}
	
	public void fileWrite(String fileName, String data) {
		try {
			
			FileWriter fw = new FileWriter(location + fileName, true);
			fw.write(data);
			fw.write("\n");
			fw.close();
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
}
