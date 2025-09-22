package day02;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 카폐에 제출
		/* 정수 2개와 연산자 1개를 입력 받아 두 정수를 연산 결과를 출력
		 * + - * / % 이외의 다른 종류의 특수 문자가 들어오면 잘못된 연산자로 출력
		 * ex) 2,3 + => 2+3=5
		 * ex) 3 2 - => 3-2=1
		 * ex) 2 0 / => 0으로 나눌수 없습니다. / % => 피연산자가 0일수 없음.
		 * String 클래스는 ==로 비교 할 수 없음.
		 * equals(값) return boolean
		 */
		
		int num1, num2 ;
		double tot;
		String inStr = "";
		
		System.out.println("숫자, 연산자, 숫자로 입력하세요!! ");
		Scanner scan = new Scanner(System.in);
		num1 = scan.nextInt();
		inStr = scan.next();
		char ch = scan.next().charAt(0);
		num2 = scan.nextInt();
		
		if(inStr.equals("+")){
			tot = num1 + num2; 
		}else if(inStr.equals("-")) {
			tot = num1 - num2; 
		}
		else if(inStr.equals("*")|| inStr.equals("/") || inStr.equals("%")) {
			if(num2==0 && !inStr.equals("*")) {
				System.out.println("피연산자가 0일수 없음.");
				return;
			}
			if(inStr.equals("*")) {
				tot = num1 * num2;
			}else if(inStr.equals("/")) {
				tot = (double)num1 / num2;
			}else {
				tot = num1 % num2;
			}
		}else {
			System.out.println("잘못된 연산자 입니다");
			return;
		}
				 
		System.out.println(num1 + " " + inStr + "  "+ num2 + " = " + tot );

		switch(ch) {
		case '+' : break;
		}
		// char == 로 비교 가능. String 은 equals() 메서드로 같은지 확인 가능.
		if((ch == '/' || ch == '%') && num2 == 0) {
			System.out.println("피연산자가 0일수 없음.");
			return;
		}
	}

}
