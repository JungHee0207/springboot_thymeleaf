package day07;

import java.util.Arrays;

import day06.Method03;

public class MethodEx02 {

	// 메서드 생성
	// 1. 배열을 받아 배열을 출력하는 메서드
	public void print(int[] arr) {
		for(int i : arr) {
			System.out.print(i+ " ");
		}
		System.out.println();
	}
	
	// 2. 배열을 받아 해당 배열을 오름 차순으로 정렬하는 메서드
	public void sortArray(int[] arr) {
		//int[] result = new int[arr.length];
		for(int i=0; i< arr.length-1;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i] > arr[j]) {
					int tmp = arr[i];
					arr[i] = arr[j];
					arr[j]= tmp;
				}
			}
		}
		// Arrays.sort(arr);
		 //System.out.println(Arrays.toString(arr));
		// return Arrays.sort(arr);;
		
	}
	
	// 3. 배열을 받아 배열의 합계와 평균, 최대, 최소를 출력하는 메서드
	public void result(int[] arr) {
		int sum = 0;
		double avg = 0;
		int max =0;
		int min = 99999999;
		
		for(int i=0;i<arr.length;i++) {
			sum += arr[i];
			if(max < arr[i]) {
				max = arr[i];
			}
			
			if(min > arr[i]) {
				min = arr[i];
			}
		}
		for(int i : arr) {
			System.out.print(i+ " ");
		}
		avg = (double)sum / arr.length;
		
		System.out.println("합계 : " + sum);
		System.out.printf("평균 : %.2f", avg);
		System.out.println();
		System.out.println("최대 : " + max);
		System.out.println("최소 : " + min);
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {78,56,96,85,89,56,78,56,23,56,55,86,90,62,67};
		
		// 메서드 생성
		// 1. 배열을 받아 배열을 출력하는 메서드
		// 2. 배열을 받아 해당 배열을 오름 차순으로 정렬하는 메서드
		// 3. 배열을 받아 배열의 합계와 평균, 최대, 최소를 출력하는 메서드

		MethodEx02 me2 = new MethodEx02();
		me2.print(arr);
		me2.sortArray(arr);
		me2.result(arr);
		//System.out.println(Arrays.toString(arr1));
		
		// makeRandom 메서드 호출 배열 생성
		// 출력 => 정렬 => 출력
		System.out.println("---ㅡMethod06에서 생성한 makeRandom- ");
		Method06 m6 = new Method06();
		int[] arr2 = m6.makeRandom(5);

		me2.print(arr2);
		me2.sortArray(arr2);
		me2.print(arr2);
		
		// day06 패키지에 있는 Method03 클래스 => sum method호출
		Method03 m3 = new Method03();
		int tmp = m3.sum(10,30);
		System.out.println(tmp);
		
	}

}
