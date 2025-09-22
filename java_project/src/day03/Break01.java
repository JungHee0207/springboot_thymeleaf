package day03;

import java.util.Scanner;

public class Break01 {

	public static void main(String[] args) {
		// Break; 반복문을 빠져나오게 하는 키워드
		/*
		 * 반복문에서 조건문(if)을 동반하여 조건이 맞을때 반복문을 벗어나게 하는 역할
		 * for, while, do~while 모든 반복문에서 사용가능.
		 * 
		 * continue : pass, skip 개념
		 */
		
		for(int i = 1; i <= 10; i++) {
			if(i==5) continue;	// 조건에 맞다면 pass
			
			System.out.println(i);
		}
		
		for(int i = 1; i <= 10; i++) {
			if(i==5) break;		// 
			
			System.out.println(i);
		}
		System.out.println("=========");
		// 1~10까지 짝수만 출력
		for(int i = 1; i <= 10; i++) {
			if(i%2!=0) continue;	// 
			
			System.out.println(i);
		}
		System.out.println("=========");
		
		// 한글자를 입력 받아 그 한글자를 출력
		// char로 받아서 출력
		// y면 종료
		
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.println(" 한글자를 입력 하세요 > ");
			char chr = scan.next().charAt(0);
			System.out.println(" 입력 받은 글자 >" + chr);
			if(chr == 'y') {
				System.out.println(" 종료 ");
				return;
			}
		}
		
	}

}
