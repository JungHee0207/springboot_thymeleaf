package day01;

public class Exam01 {

	public static void main(String[] args) {
		// 카페에 제출
		/*
		 * 국어, 영어, 수학 변수로 선언 값을 할당.
		 * 합계와 평균을 출력
		 * 국어 : 98, 영어:79, 수학 : 69
		 * 합계:XXX, 평균 : XXX, 결과 : 합격
		 * 조건 선택 연산자를 이용하여 평균이 80 이상이면 합격, 아니면 불합격
		 */

		int kl = 80;		// 국어
		int eng = 90;		// 영어
		int math = 100;		// 수학
		
		int tot = 0;		// 합계
		double avg = 0.0;	// 평균
		String result = "";
		
		tot = kl + eng + math;
		avg = (double)tot / 3;
		
		result = (avg > 80 ? "합격" : "불합격");
		
		System.out.println("국어 : " + kl + ", 영어 : " + eng + ", 수학 : " + math);
		System.out.println("합계 : " + tot + ", 평균 : " + avg + ", 결과 : " + result);
		
		
	}

}
