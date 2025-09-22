package bank;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan= new Scanner(System.in);
		BankController bc = new BankController();
		
		bc.addBank();
		
		bc.addCustomer();
		try {
			bc.myBank(scan);
			
			while(true) {
				System.out.println("\n == 출납 업무");
				System.out.println("\n 1.입금");
				System.out.println("\n 2.출금");
				System.out.println("\n 3.송금");
				System.out.println("\n 4.계좌 확인");
				System.out.println("\n 5.종료");
				
				
			}
			
			
		}catch(Exception e) {
			
		}
		
		
		scan.close();
		
	}

}
