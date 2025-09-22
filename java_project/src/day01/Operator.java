package day01;

public class Operator {

	public static void main(String[] args) {
		// 연산자(Operator)
		// 사칙연산자 ( + - * / %) : () 우선순위
		// 대입연산자 ( = += -=)
		// 왼쪽은 반드시 변수여야 함.
		
		int a= 1;
		int b = 2;
		// a = b;
		a += b;  // a = a + b;
		
		// 1씩 증가
		int c = 0;
		c = c++; // c = c +1;
		
		// 사칙연산자 : 
		// + : 숫자가 아닐 때는 연결 연산자 바뀜.  문자 + 숫자
		System.out.println("숫자" + (3+5));
		// 나누기(/ % )
		// 정수 / 정수 = 정수(10/3 = 3)
		
		System.out.println(10/3);	// ctrl+space
		System.out.println(10/3.0);	// ctrl+space
		System.out.println(10%3);	// ctrl+space
		System.out.println(10%3.0);	// ctrl+space
		
		// 비교연산자 : 비교연산의 결과는 반등시 true / false
		// 논리연산 : &&(and), ||(or), !(not)
		// a && b : a조건과 b조건이 모두 참이어야 true
		
		System.out.println(3>4);
		System.out.println(3<4);
		System.out.println(3>4 && 5>6);
		System.out.println(3<4 || 5>6);
		
		// 조건선택 연산자 : (조건식) ? true :false
		System.out.println((3<2) ? "3이 더 큽니다." : "3이 더 작습니다.");
		
		/* 문제
		 * num 정수 변수를 선언하고, 값을 입력
		 * 조건 선택 연산자를 사용하여 num 가 짝수 인지 홀수인지 출력
		 * 
		 */
		
		int mum5 = 10;
		System.out.println(mum5);
		System.out.println(((mum5%2) == 0) ? mum5 + " : 짝수" : mum5 + " : 홀수");
	}

}
