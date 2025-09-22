package day07;

import java.util.Arrays;

public class Method06 {

	// * 1. 랜덤수(0~100) 정수 5개를 담는 배열을 생성하여 리턴하는 메서드
	public int[] makeRandom(int num) {
		int[] result = new int[num];
		
		for(int i=0;i<num;i++) {
			result[i] = (int)(Math.random()*100);
			//System.out.println("result " + result[i]);
		}
		
		return result;
	}
	
	// * 2. 1에서 만든 배열을 입력 받아 평균을 리턴하는 메서드
	public double avg(int[] num) {
		double avg=0;
		int sum=0;
		
		for(int i=0; i<num.length;i++) {
			sum += num[i];
		}
		avg = (double)sum/num.length;
		
		return avg;
		
	}
	// * 3. 1에서 만든 배열을 출력하고 2에서 만든 평균(메서드 호출)을 출력하는 메서드
	// 
	public void print(int[] num) {
		for(int i : num) {
			System.out.print(i+ " ");
		}
		System.out.println();
		
		System.out.println(Arrays.toString(num));
		
		System.out.printf("평균 : %.2f", avg(num) );
	}
	// 3-1
	
	public static void main(String[] args) {
		/*
		 * 메서드의 배열 활용
		 * 1. 랜덤수(0~100) 정수 5개를 담는 배열을 생성하여 리턴하는 메서드
		 * 2. 1에서 만든 배열을 입력 받아 평균을 리턴하는 메서드
		 * 3. 1에서 만든 배열을 출력하고 
		 *    2에서 만든 평균을 출력하는 메서드
		 *    
		 *    main에서 호출
		 */
		Method06 m6 = new Method06();
		int[] arr = m6.makeRandom(5);
		m6.print(arr);

	}

}
