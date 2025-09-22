package day07;

import java.util.Scanner;

public class Method04 {
	// 정수 하나를 매개변수 입력 받아 (2~9까지의 숫자)
	// 해당 정수의 구구단을 출력하는 메서드
	// 리턴 타입 :void
	// 매개 변수: 정수 1개 (int num)
	// 메서드명 : multi
	
	public void multi(int num) {
		for(int i=1;i<=9;i++) {
			System.out.println(num + " * " + i + " = "+ num*i);
		}
	}

	public static void main(String[] args) {
		/*
		 * 
		 */
		Method04 me04 = new Method04();
		Scanner scan = new Scanner(System.in);
		me04.multi(9);
		
		for(int i =2;i<=9;i++) {
			System.out.println("--"+i+"단--");
			me04.multi(i);
			
		}
		
		
		
	}

}
