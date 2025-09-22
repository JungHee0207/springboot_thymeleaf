package day02;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// 생년을 숫자로 입력받아 어린이(13), 청소년(19), 어른으로 구분
		// 어린이는 요금 5000원, 청소년 7000원, 어른 10000원 입장료를 출력
		// ex) 2017 입력 => 9세 어린이 입니다. 입장료는 5000원 입니다.
		// 생년월일을 기준으로 나이를 구함. 20205 - 2017
		
		int cYear = 2025;
		
		Scanner scan = new Scanner(System.in);
		
		int bYear = 0;
		int i=0;
		
		System.out.println("출생 연도를 입력 하세요");
		bYear = scan.nextInt();
			
		while(bYear > 2025 || bYear < 1900) {
			System.out.println("출생 년도가 범위를 벗어 났습니다.");
			bYear = scan.nextInt();
		}
		
		int age = (cYear - bYear) + 1;
		
		if(age <=13) {
			// 어린이
			System.out.println(age + "세 어린이 입니다. 입장료는 5000원 입니다.!!");
		}else if(age <=19) {
			// 청소년
			System.out.println(age + "세 청소년 입니다. 입장료는 7000원 입니다.!!");
		}else{
			System.out.println(age + "세 성인 입니다. 입장료는 10000원 입니다.!!");
		}
		
	}

}
