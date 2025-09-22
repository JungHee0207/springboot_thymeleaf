package day03;

import java.util.Scanner;

public class For03 {

	public static void main(String[] args) {
		// 구구단 2단을 출력
		// 2*1=2
		// 2*2=4
		// 
		Scanner scan = new Scanner(System.in);
		System.out.println("단 입력>");
		int dan = scan.nextInt();
		
		for(int i=1; i<10;i++) {
			System.out.println(dan + " * " + i + " = " + (dan*i));
		}
		/*
		for(int i=2; i<10;i++) {
			for(int j=1; j<10;j++) {
				System.out.println(i + " * " + j + " = " + (j*i));
			}
		}
		*/

	}

}
