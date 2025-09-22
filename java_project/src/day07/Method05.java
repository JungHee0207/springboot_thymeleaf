package day07;

public class Method05 {

	// 두 정수를 입력 받아, 최대공약수를 리턴하는 메서드
	/*
	 * 리턴타입 : 최대 공약수 => int
	 * 매개변수 : 두 정수 => int num1, int num2
	 * 메서드명 : gcd
	 */
	public int gcd(int num1, int num2) {
		// 공약수 : 두 수의 약수 중 공통된 약수
		/* 6의 약수 : 1 2 3 6
		 * 12의 약수 : 1 2 3 4 6 12
		 * 두 수의 공약수 : 1 2 3 6
		 * 공약수 가장 큰 수 : 최대 공약수 : 6
		 * */
		
		int result = 0;
		
		// 공약수 둘 다 i로 나누어서 나머지가 0인수
		for(int i=1; i<=num2; i++) {
			if(num1 % i == 0 && num2 % i == 0) {
				result = i;
			}
		}
		System.out.println("최대공약수:"+ result);
		System.out.println("------");
		return result;
		/*
		// num1부터 1까지 1씩 감소 / 첫 조건이 맞다면 출력 후 break;
		for(int i=num2; ; i--) {
			if(num1 % i == 0 && num2 % i == 0) {
				System.out.println(i);
				break; // 종료를 결정하는 조건
			}
		}
		
		System.out.println("-- while로 변경 --");
		
		//while문으로 변경
		int i=num2;
		while(true) {
			if(num1 % i == 0 && num2 % i == 0) {
				return(i);
			}
			i--;
		}
		*/
	}
	
	// 두 정수를 입력 받아, 최소 공배수를 리턴하는 메서드
	/*
	 * 리턴타입 : 최소공배수 => int
	 * 매개변수 : 두 정수 => int num1, int num2
	 * 메서드명 : lcm
	 */

	public int lcm(int num1, int num2) {
	// 배수 : 값을 1부터 곱해서 나오는 값.
	/* 10의 배수 : 10 20 30 40 ... 1*10 2*10 3*10
	 * 15의 배수 : 15 30 45 60 ... 1*15 2*15 3*15
	 * 공배수 : 두수의 공통된 배수 30 60 90 ...
	 * 최소 공배수 : 30
	 * */
	
	//  30 % 10 == 0  => 10 20 30 && 
	//  30 % 15 == 0  => 30
		
		for(int i=num1; ;i=i+num1) {
			if(i % num1 == 0 && i % num2 == 0) {
				System.out.println("최소 공배수 =" + i);
				return i;
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int  num1=16;
		int num2=20;
		Method05 m5 = new Method05();
		
		// 최대공약수
		int gcd = m5.gcd(num1, num2);
		System.out.println(gcd); 
		
		int lcm = m5.lcm(num1, num2);
		System.out.println(lcm); 
	
	}

}
