package day03;

import java.util.Scanner;

public class Exam02 {

	public static void main(String[] args) {
		// up/down 게임
		/*
		 * 1~50까지의 랜덤수 하나를 생성
		 * 유저가 맞추는 게임
		 * ex) 컴퓨터가 랜덤 수를 생성 했습니다. 23
		 * 입력 > 20 up! 
		 * 입력 > 30 down!
		 * 입력 > 23 정답
		 */
		Scanner scan = new Scanner(System.in);
		// 5회 안에 맞춰야 함.
		// 5회가 넘어가면 횟수 제한 실패!
		int num1 = (int)(Math.random() * 50) + 1;
		System.out.println("컴퓨터가 랜덤 수를 생성 했습니다." + num1);
		int cnt = 0;
		int num2;
		while(cnt<5) {
			System.out.print("입력 > " );
			num2 = scan.nextInt();
			//System.out.println(" num = " + num1 + " num2=" + num2 );
			if(num1 > num2) {
				System.out.print(" up! " );
			}else if(num1 < num2) {
				System.out.print(" down! " );
			}else {
				System.out.println(" 정답 !! " );
				return;
			}
						
			cnt++;
		}
		
		System.out.println(" 5회 횟수 초과 실패 " );
		
	}

}
