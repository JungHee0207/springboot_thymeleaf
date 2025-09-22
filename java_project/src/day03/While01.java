package day03;

public class While01 {

	public static void main(String[] args) {
		// while문
		/*
		 * while 문은 for 문과 순서가 동일한 구문
		 * for : 실행 횟수가 정해져 있는 경우 많이 사용
		 * while : 실행 횟수가 일정치 않은 경우 많이 사용
		 * 
		 * 조건식에 사용될 변수 초기화
		 * while
		 */
		
		for(int i=1; i<=10; i++) {
			System.out.println(i);
		}
		
		int i =1;
		while(i<=10) {
			System.out.println(i);
			i++;
		}
		
		i=1;
		// i가 짝수만 출력
		while(i<=10) {
			if(i%2==0) {
				System.out.println("i = " + i + " 짝수!");
			}
			i++;
		}
		
		// 1~50 짝수만 출력
		// 2 4 6 8 10
		//12 14 16 18 20
		System.out.println("-------");
		// i의 값을 활용하여 10의 배수에 줄바꿈
		i=1;
		while(i<=50) {
			if(i%2==0) {
				System.out.print(" " + i );
			}
			if(i%10 == 0){
				System.out.println();
			}
			i++;
		}
		
		System.out.println("-------");
		// 한줄에 5개씩 출력
		i=1;
		int count = 0;
		while(i<=50) {
			if(i%2==0) {
				System.out.print(" " + i );
				count++;
			}
			if(count == 5){
				System.out.println();
				count =0;
			}
			i++;
		}

	}

}
