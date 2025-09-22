package day01;

public class Variable {

	public static void main(String[] args) {
		// 변수(Variable)
		/* 타입 변수명; 선언 후 사여ㅛㅇ
		 * 선언 + 초기값 
		 * int num = 0;
		 * 중복선언 불가능
		 * 
		 * 기본 테이터 타입은 초기화 해야 사용가능.
		 * 
		 * 
		 * 
		 */
		int num = 0; 
		// int num = 0; // 중복선언 안됨.
		int num1 =10, num2=20, num3=30;
		char ch = '가';
		System.out.println(ch);
		System.out.println((int)ch);
		
		float f = 1.2f;
		System.out.println(f);
		
		long l= 1L;
		System.out.println(l);
		
		num1= 010;		// 8진법으로 인식(0!7 10 => 8)
		System.out.println(num1);
		
		num2 = 0x10;	// 16진법으로 인식 (0~9ABCDEF)
		System.out.println(num2);
		
		// 지역변수의 범위 { } 까지
		{
			int a= 100;
			System.out.println(a);
		}
		
		int a= 200;
		System.out.println(a);

	}

}
