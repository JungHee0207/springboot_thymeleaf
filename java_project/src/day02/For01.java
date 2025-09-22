package day02;

public class For01 {

	public static void main(String[] args) {
		// 반복문 
		/* for, while, do~while
		 * - for, while 동작 방식이 같음.
		 * => 조건에 맞지 않으면 한번도 실행되지 않을 수도 있음.
		 * do~while
		 * => 조건에 맞지 않아도 무조건 1번은 실행함.
		 * 
		 * for(초기화; 조건식; 증감식){
		 *  실행문;
		 * }
		 * 
		 * - 초기화 : 실행문을 반복하기 위한 변수를 초기화 처음 한번만 실행=> 생략 가능
		 * - 조건식 : 반복을 결정하는 식(true => 반복) => 생략 가능
		 * - 증감식 : 조건식에서 사용 할 변수를 증가 / 감소시켜 반복횟수를 조절 => 생략 가능
		 */
		
		for(int i=0; i < 10; i++) {
			System.out.println("hello ~!!" + i);
		}
		
		System.out.println("---------");
		// i++ => i = i+1
		
		for (int i=1; i < 10; i++) {
			if(i%2==0) {
				System.out.println(i);
			}
		}
		
		System.out.println("---------");
		
		// 1~10까지 출력
		for(int i=1; i <= 10; i++) {
			System.out.println( i);
		}
		System.out.println("---------");
		
		// 1~10 까지 합계 출력
		int sum=0;
		for(int i=1; i <= 10; i++) {
			System.out.println( sum += i);
		}
		System.out.println("---------");
		
		// 1~10 까지 짝수합 / 홀수 합
		int even = 0;	// 짝수 합
		int odd = 0;	// 홀수 합
		
		for(int i=1; i <= 10; i++) {
			if(i%2==0) {
				System.out.println( "짝수 합 = " + (even += i));
			}else {
				System.out.println( "홀수 합 = " + (odd += i));
			}
			
		}
		
	}

}
