package day03;

import java.util.Scanner;

public class For04 {

	public static void main(String[] args) {
		// 약수 : 나누어 떨어지는 수의 집합
		/* 6의 약수 : 1~6까지 나누어서 떨어지는 수
		 * 6%1=0 이면 약수, 6%2=0, 6%3 = 0,
		 * 1 2 3 6 이 약수
		 */
		Scanner scan = new Scanner(System.in);
		System.out.println("수를 입력>");
		int num = scan.nextInt();
		
		for(int i = 1; i <= num; i++) {
			if(num%i == 0) {
				System.out.println(i);
			}
		}

	}

}
