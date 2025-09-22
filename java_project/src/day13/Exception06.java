package day13;

import java.util.Arrays;

public class Exception06 {

	public static void main(String[] args) {
		// 
		int size=0, start=1, count=0;
		Exception06 e6 = new Exception06();
		
		// 익셉션이 발생하더라도 그 후 구문이 정상 작동하도록 만들어주는 것이 이유
		try {
			int arr[] = e6.crateArray(size, start, count);
			System.out.println(Arrays.toString(arr));
			
			
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
	
	/*
	 * size를 입력받아 size 의 길이를 가지는 배열을 생성
	 * 랜덤 값을 채워 배열을 리턴하는 메서드
	 * 랜덤 값의 범위는 start(시작), count(개수) 
	 * - size가 0보다 작으면 예외 발생
	 * - count가 0보다 작으면 예외 발생 
	 * 리턴타입 : 배열 => int[]
	 * 매개변수 : int size, int start, int count 
	 */
	
	public int[] crateArray(int size, int start, int count ) throws RuntimeException {
		
		
		if(size <= 0) {
			throw new RuntimeException("배열의 길이가 0보다 작습니다.");
		}
		
		if(count <= 0) {
			throw new RuntimeException("count가 0보다 작습니다.");
		}
		
		int[] arr = new int[size];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]= (int)(Math.random()*count)+start;
		}
		
		return arr;
		
	}

}
