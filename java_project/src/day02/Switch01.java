package day02;

public class Switch01 {

	public static void main(String[] args) {
		// 조건문
		// swtich(변수 / 식){
		// case 값1 : 실행문 ; break;
		// case 값2 : 실행문 ; break;
		// case 값3 : 실행문 ; break;
		// case 값4 : 실행문 ; break;
		// default : 실행문
		// }
		// break; 구문은 빠져나갈때 사용
		
		int num = 7;
		// 짝수인지 홀수인지 판별
		int mod = num % 2;
		System.out.println(mod);  // 0 oor 1
		switch ( mod){
			case 0 : System.out.println("짝수"); break;
			case 1 : System.out.println("홀수"); break;
			default : System.out.println("이상한 값");
		}
		
		// num1 변수에 1,2,3 중 하나라고 가정하고,
		// num1에 따라 1이면 1칸 전진, 2면 2칸 전진, 3이면 3칸 전진 출력
		// 나머지는 이상한 값
		
		int num1 = 2;
		switch (num1) {
		case 1 : System.out.println("1칸 전진"); break;
		case 2 : System.out.println("2칸 전진"); break;
		case 3 : System.out.println("3칸 전진"); break;
		default : System.out.println("이상한 값");
		}
		
		switch (num1) {
		case 1: case 2 : case 3 : System.out.println(num1 + "칸 전진"); break;
		default : System.out.println("이상한 값");
		}
		
		// 3,4,5(봄) 6 7 8(여름) 9 10 11(가을) 12 1 2 (겨울)
		int month = (int)(Math.random() * 12) +1;
		System.out.println(month);
		switch (month) {
		case 3: case 4: case 5 : 
			System.out.println("봄 입니다.");break;
		case 6: case 7: case 8 : 
			System.out.println("여름 입니다.");break;
		case 9: case 10 : case 11 : 
			System.out.println("가을 입니다.");break;
		case 12: case 1: case 2 : 
			System.out.println("겨울 입니다.");break;
		default : System.out.println("잘못된 월 입니다.");	
		}
		
		
	}

}
