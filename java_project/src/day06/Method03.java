package day06;

public class Method03 {
	// 메서드 정의
	// 기능을 정의하는 역할(함수)
	// 접근 제어자 (public : 누구나 접근 가능.) 리턴타입 메서드명(매개변수)
	//    구현;
	// }
	// - 리턴타입 : 기능을 구현 한 후 결과로 반환할 값
	// - 매개 변수 : 기능을 구현하기 위해서 외부에서 필요한 값을 전달
	// - 메서드명 : 의미있게 소문자로 작성
	
	public int sum(int num1, int num2) {
		return num1+num2;
	}
	
	public int sub(int num1, int num2) {
		return num1-num2;
	}
	
	public int mul(int num1, int num2) {
		return num1*num2;
	}
	
	public double div(int num1, int num2) {
		if(num2==0) {
			//System.out.println("피연산자는 0일수 없습니다.");
			return -999;
		}
		return (double)num1/num2;
	}

	public int div2(int num1, int num2) {
		if(num2==0) {
			//System.out.println("피연산자는 0일수 없습니다.");
			return -999;
		}
		return num1%num2;
	}
	
	// num1, num2, 연산결과, 연사자(String) 값을 매개변수로 받아
	// System.out.println(num1+ "+" + num2 + "=" + sum);
	public void format(int num1, int num2,  String str, int sum ) {
		if(sum == -999 &&(str.equals("/") || str.equals("%"))) {
			System.out.println("0으로 나눌수 없습니다.");
			return;
		}
		// String str1 = num1 + str + num2 + "=" + sum;
		System.out.printf("%d%s%d=%d\n", num1,str, num2, sum);
	}
	
	// 메서드 오버로딩 : 같은 기능을 하는 이름이 같은 메서드를 여러개 정의 하는 것.
	// 메서드 오버로딩의 조건 : 매개변수의 타입이 다르거나, 매개변수의 갯수가 달라야 함.
	// result 값이 double 일 경우
	public void format(int num1, int num2,  String str, double sum ) {
		if(sum == -999 &&(str.equals("/") || str.equals("%"))) {
			System.out.println("0으로 나눌수 없습니다.");
			return;
		}
		System.out.printf("%d%s%d=%.2f\n", num1,str, num2, sum);
		
	}
	
	public static void main(String[] args) {
		/*
		 * + - * / % 기능을 하는 메서드를 생성
		 * main 에서 호출 => 출력
		 */
		
		int num1 = 10, num2 =20;
		// 두수의 + - / * % 결과를 메서드를 호출하여 출력

		Method03 me = new Method03();
		Method02 m2= new Method02();
		System.out.println(m2.sum(num1, num2));
		
		System.out.println(me.sum(num1, num2));
		System.out.println(me.sub(num1, num2));
		System.out.println(me.mul(num1, num2));
		System.out.printf("%.2f", me.div(num1, num2));
		System.out.println();
		System.out.println(me.div2(num1, num2));
	}

}
