package day06;

import java.util.Arrays;

public class MultiAttay02 {
	public static void main(String[] args) {
		/* 2차원 배열
		 * 1 2 3
		 * 4 5 6 
		 * 7 8 9 
		 * 10 11 12
		 * 13 14 15
		 */
		
		int arr[][] = new int[5][3];
		int count = 0;
		System.out.println(arr.length);
		for(int i=0;i<5;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]= count+1;
				count++;
			}
		}
		
		System.out.println("-----------------");
		for(int i=0;i<5;i++) {
			for(int j=0;j<arr[i].length;j++) {
				arr[i][j]= (int)(Math.random()*90) + 10;
			}
		}
		
		for(int i =0;i<arr.length;i++) {
			System.out.println(Arrays.toString(arr[i]));
		}
		
	}
}
