package day01;

public class Casting {

	public static void main(String[] args) {
		// 자료형 변환 : casting
		/* 양쪽 변의 자료형이 맞지 않다면 오류
		 * a = b;
		 * 자료형의 변환을 주어서 자료형을 맞추는 역할
		 * 자동 자료형 변환 : auto casting
		 * byet < short < char < int < long
		 * float < double
		 * 
		 * 명시적 자료형 ㅣ변환 : 리터럴 값 앞에 (타입)
		 */
		
		byte a= 10;
		short sh = a;	// 자동 형변환 가능
		
		int in = 1;
		a = (byte)in;
		
		System.out.println(a );
		
		// 문자를 숫자로 String
		String srt = "1234";
		int strNum = Integer.parseInt(srt);
		System.out.println(strNum +10);
		System.out.println(srt + 10);
		
		// 숫자를 문자로
		int numstr = 1234;
		String numStr2 = String.valueOf(numstr);
		System.out.println(numstr+10);
		System.out.println(numStr2+10);

	}

}
