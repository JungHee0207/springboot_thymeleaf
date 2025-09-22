package day05;

public class Array06 {

	public static void main(String[] args) {
		// String 배열
		
		String[] arr = new String[5];
		arr[0] = "홍길동";
		arr[1] = "박영이";
		arr[2] = "최순자";
		arr[3] = "이길동";
		arr[4] = "황길동";
		

		// 출력
		for(String a: arr) {
			System.out.println(a);
		}
		
		String[] arr2 = arr; // 배열 덮어쓰기
		System.out.println("========");
		// 출력
		for(String a: arr2) {
			System.out.println(a);
		}
		
		// 배열 복사
		String[] arr3 = new String[10];
		/*
		for(int i=0;i<arr.length;i++) {
			arr3[i]=arr[i];
		}
		*/
		System.arraycopy(arr, 0, arr3, 1, arr.length);
		arr3[5] = "홍길동";

		arr = arr3;	//배열 바꾸기
		arr[6] = "바둑이";
		System.out.println("===arr3=====");
		// 출력
		for(String a: arr) {
			System.out.println(a);
		}
		
		System.out.println("--Arraycopy--");
		for(String s : arr) {
			System.out.println(s);
		}
	}

}
