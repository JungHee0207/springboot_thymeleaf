package day06;

import java.util.Scanner;

public class MethodEx01 {
	
	
	public static void main(String[] args) {
		/*
		 * 계산기 만들기
		 * --menu---
		 * 1.덧셈|2.뺄셈|3.곱셈|4.나눗셈|5.나머지|6.종료
		 * >> 메뉴선택 > 1
		 * >> 숫자 입력(두 정수) > 1 5
		 * >> 결과 : 1 + 5 =6
		 * .
		 * .
		 * .
		 * 덧셈, 뺄셈, 곱셈 나숫셈, 나머지는 Method03에서 만든 메서드를 호출
		 */

		Scanner scan = new Scanner(System.in);
		// scan.close();
		Method03 m1 =new Method03();
		
		while(true) {
			System.out.println("---mene---");
			System.out.println("1.덧셈|2.뺄셈|3.곱셈|4.나눗셈|5.나머지|6.종료");
			int menu = scan.nextInt();
			
			if(menu < 1 || menu > 6) {
				System.out.println("menu 선택이 잘못 되었습니다. \n 다시 선택하세요");
				continue;
			}
			
			if(menu ==6) {
				System.out.println(" 종료 합니다. !!");
				break;
			}
			
			System.out.println(" 숫자 2개를 입력하세요");
			
			int num1 = scan.nextInt();
			int num2 = scan.nextInt();
			
			/*
			 * if(menu==4 || menu==5) { if(num2==0) {
			 * System.out.println("피연산자가 0 이면 계산할 수 없습니다."); continue; } }
			 */
			switch(menu) {
			case 1: 
				int sum = m1.sum(num1, num2);
				m1.format(num1, num2, "+", sum ); 
				break;
			case 2: 
				int sub = m1.sub(num1, num2);
				m1.format(num1, num2, "-", sub ); 
				break;
			case 3: 
				int mul = m1.mul(num1, num2);
				m1.format(num1, num2, "*",mul );  
				break;
			case 4: 
				double div = m1.div(num1, num2);
				m1.format(num1, num2, "/", div );    
				break;
			case 5: 
				int div2 = m1.div2(num1, num2);
				m1.format(num1, num2, "%",div2 );      
				break;			
			}
		}
	}

}
