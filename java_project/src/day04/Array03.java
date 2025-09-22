package day04;

public class Array03 {

	public static void main(String[] args) {
		// arr배열의 최대값, 최소값, 합계, 평균 출력
		int arr[]= {89,78,34,5,67,89,37,34,78, 100,40};
		int max = arr[0];
		int min = arr[0];
		int sum = 0;
		
		for(int i=0;i<arr.length;i++) {
			/*
			 * if(max < arr[i]) { max = arr[i]; }
			 * 
			 * if(min > arr[i]) { min = arr[i]; }
			 */
			max = Math.max(max, arr[i]);
			min = Math.min(min, arr[i]);
			sum += arr[i];
		}
		
		System.out.println("최대값 : " + max);
		System.out.println("최소값 : " + min);
		System.out.println("합계 : " + sum);
		System.out.printf("평균 : %.2f" , (double)sum/arr.length);
		

	}

}
