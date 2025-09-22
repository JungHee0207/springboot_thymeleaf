package bank1;

import java.util.Scanner;

public class BankMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);
		BankController bc = new BankController();
		
		bc.addBank();
		bc.addCustomer();
		
		int menu = 0;
		while(menu != 5) {
			System.out.println("-- 입/출금 관리---");
			System.out.println("1.입금");
			System.out.println("2.출금");
			System.out.println("3.송금(타 계좌로 송금)");
			System.out.println("4.내역조회");
			System.out.println("5.종료");
			menu = scan.nextInt();
			
			switch (menu) {
			case 1: bc.saveMoney(scan); break;
			case 2: bc.minusMoney(scan); break;
			case 3: bc.remittance(scan); break;
			case 4: bc.search(scan); break;
			case 5: break;
			default :
				System.out.println("메뉴가 없습니다.");
			}
		}
		
	}

}
