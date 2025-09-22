package day03;

import java.util.Scanner;

public class Exam03 {

	public static void main(String[] args) {
		/*
		 * -- menu --
		 * 1. + | 2. - | 3. * | 4. / | 5. % | 6. 종료
		 * 두수를 입력 해주세요. > 3 2 / menu = 1
		 * menu = 1 => 3 2 =? 3+2=5
		 * menu 4 => 3 0 => 3/0 = num2를 다시 입력 해주세요
		 */
		
		Scanner scan = new Scanner(System.in);
		
		int menu = 0;
		do {
			System.err.println("-- menu --");
			System.err.println("1. + | 2. - | 3. * | 4. / | 5. % | 6. 종료");
			System.out.println("menu>");
			menu = scan.nextInt();
			
			if(menu ==6) {
				System.out.println("종료 합니다."); 
				return;
			}
			System.out.println("두수를 입력 해주세요. >");
			int num1 = scan.nextInt();
			int num2 = scan.nextInt();
			
			// continue; 	// 메뉴 다시 선택
			while((num2 ==0) &&(menu == 4 || menu ==5)) {
				System.out.println("두번째 숫자를 다시 입력해주세요!!");
				num2 = scan.nextInt();
			}
			
			switch(menu) {
			case 1: System.out.println(num1 + "+" + num2 + "=" + (num1+num2));break;
			case 2: System.out.println(num1 + "-" + num2 + "=" + (num1-num2));break;
			case 3: System.out.println(num1 + "*" + num2 + "=" + (num1*num2));break;
			case 4: System.out.println(num1 + "/" + num2 + "=" + ((double)num1/num2));break;
			case 5: System.out.println(num1 + "%" + num2 + "=" + ((double)num1%num2));break;
			case 6: System.out.println("종료 합니다."); break;
			default:
				System.out.println("잘못된 메뉴입니다.");
			}
			
			
		}while(menu != 6);

	}

}
