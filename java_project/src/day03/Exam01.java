package day03;

public class Exam01 {

	public static void main(String[] args) {
		// 소수 : 약수가 1과 나 자신 외에 없는 수
		// 범위는 2~100
		// 3 5 7 11 13 17 
		// 소수만 출력
		
		int chk =1;
		
		for(int i = 2; i <= 100; i++) {
			for(int j = 2; j <= i; j++) {
								
				if(i%j == 0) {
					//System.out.println(i + " " + j);
					chk++;
				}
			}
			
			if(chk <= 2) {
				System.out.println("소수 = " +i);
			}
			chk = 1;
		}
		
		// 약수의 개수를 확인해야 하는 숫자가 92~100) 때문에 반복문 사용
		
		System.out.println("=======");
		int cnt =0;
		
		for(int i=2; i<= 100; i++) {
			// num의 역할을 하는 수 i
			for(int j=1; j<=i ; j++) {
				if(i % j ==0) {
					cnt++;		// 약수의 개수 게어 저장
				}
			}
			if(cnt == 2) {
				System.out.println(i);
			}
			cnt = 0;
		}
		
	}

}
