package day05;

public class Array05 {

	public static void main(String[] args) {
		// 10 개의 숫자값을 가지는 배열 생성
		// 1~50까지으 랜덤수를 배열에 저장 => 출력
		// 최대, 최소, 합계, 평균 출력
		
		int[] Arr = new int[10];
		int max=0;
		int min=100;
		int sum=0;
		double avg=0;
		
		for(int i=0;i<Arr.length;i++) {
			
			Arr[i] = (int)(Math.random()*50)+1;
			sum += Arr[i];
			max = Math.max(max,  Arr[i]);
			min= Math.min(min, Arr[i]);
			/*
			if(Arr[i] >max) {
				max=Arr[i];
			}
			
			if(Arr[i]<min) {
				min=Arr[i];
			}
			*/
		}
		
		for(int a :Arr) {
			System.out.print(a+ " ");
		}
		avg = (double)sum/Arr.length;
		
		// 최대, 최소, 합계, 평균 출력
		System.out.println("최대(" + max + ")");
		System.out.println("최소(" + min + ")" );
		System.out.println("합계(" + sum + ")" );
		System.out.printf("평규(%.3f)", avg );
		
		

	}

}
