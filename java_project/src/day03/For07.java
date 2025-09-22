package day03;

import java.util.Scanner;

public class For07 {

	public static void main(String[] args) {
		// 숫자를 입력받아 그 수가 소수인지 아닌지 출력
		System.out.println("숫자를 입력하세요.>");
		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		int chk = 0;
		
		for(int i=2; i < num; i++) {
			if(num%i == 0) {
				System.out.println("소수가 아닙니다");
				return;
			}
		}

		System.out.println("소수 입니다.");
		
	}

}
