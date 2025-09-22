package day03;

import java.util.Scanner;

public class For05 {

	public static void main(String[] args) {
		// 공약수 : 두 수의 약수 중 공통된 약수
		/*
		 * 6의 약수 : 1 2 3 6
		 * 12의 약수 : 1 2 3 4 6 12
		 * 두수의 공약수 : 1 2 3 6
		 * 공약수 중 가장 큰 수 : 최대 공약수 : 6
		 */

		// 공약수 둘 다 i 로 나누어서 나머지가 0인수
		
		Scanner scan = new Scanner(System.in);
		System.out.println("수를 입력>");
		int num1 = scan.nextInt();		// num1 % i == 0
		int num2 = scan.nextInt();		// mum2 % i == 0
		int minNum;
		int maxNum=0;
		
		if(num1<num2) {
			minNum = num1;			
		}else {
			minNum = num2;
		}
		
		for(int i = 1; i <= minNum; i++) {
			
			if(i<=num1) {
				if((num1%i == 0) && (num2%i == 0) ) {
					System.out.println(" 공약수 = " + i);
					maxNum = i;
				}
			}
		}
		
		System.out.println("===최대 공약수1 = " + maxNum);
		
		for( int i = minNum; ; i--) {
			if((num1%i == 0) && (num2%i == 0) ) {
				System.out.println("최대 공약수2 = " + i);
				break;
			}
		}
		
		// while 문 변경
		int i = minNum;
		while( true ) {
			if((num1%i == 0) && (num2%i == 0) ) {
				System.out.println("최대 공약수3 = " + i);
				break;
			}
			i--;
		}
	}

}
