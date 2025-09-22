package day04;

import java.util.Scanner;

public class Array02 {

	public static void main(String[] args) {
		// {
		
		/*
		 * 5명의 점수를 입력 받기.(0~100)
		 * 배열의 합계와 평균 출력
		 * 1. 배열을 생성
		 * 2. 배열에 점수를 입력 받기(0~00)
		 * 3. 배열의 점수를 출력
		 * 4. 점수의 합계 / 평균을 출력
		 */
		
		Scanner scan = new Scanner(System.in);
		
		int[] iJum = new int[5];
		int tot =0;
		
		for(int i=0;i<iJum.length;i++) {
			System.out.print("== 점수를 입력하세요>");
			 
			int temp = scan.nextInt();
			
			if(temp < 0 || temp >100) {
				System.out.println("점수를 번위를 벗어 났습니다. 다시 입력 하세요 >");
				i--;
				continue;
			}
			iJum[i] =temp;
			tot = tot + iJum[i];
		}
		
		double avg = (double)tot/iJum.length;
		
		System.out.println("입력 점수 입니다.");
		for(int a : iJum) {
			System.out.print(a + " ");
		}
		
		System.out.println("\n 점수 합계:" +tot + " 평균 :"+ avg );

	}

}
