package day02;

import java.util.Scanner;

public class If02 {

	public static void main(String[] args) {
		// 국어, 영어, 수학 점수를 입력받아
		// 합계, 평균, pass여부를 출력
		// pass 기준은 평균이 80이상 - if
		// return : 리턴 값을 주고 메서드 종료
		// method return voit => 리턴 값이 없음
		
		Scanner scan = new Scanner(System.in);
		
		int kor, eng, math, tot ;
		double avg = 0;
		
		System.out.println("국어 점수를 입력하세요 >");
		kor = scan.nextInt();
		if((kor < 0) || (kor > 100)) {
			System.out.println("점수 입력이 잘 못 되었습니다.");
			return;
		}
		
		System.out.println("영어 점수를 입력하세요 >");
		eng = scan.nextInt();
		if((eng < 0) || (eng > 100)) {
			System.out.println("점수 입력이 잘 못 되었습니다.");
			return;
		}
		
		System.out.println("수학 점수를 입력하세요 >");
		math = scan.nextInt();
		if((math < 0) || (math > 100)) {
			System.out.println("점수 입력이 잘 못 되었습니다.");
			return;
		}
		
		if(kor >=0 && kor <=100 && eng >= 0 && eng <= 100 && math >= 0 && math <=100) {
			
			tot = kor + eng + math;
			
			avg = (double)tot / 3.0;
			
			String result = "";
			
			if(avg > 80) {
				result = "pass";
				
			}else {
				result = "no pass";
			}
			
			System.out.println("국어 : " + kor + " 영어 : " + eng + " 수학 : " + math );
			System.out.println("합계 : " + tot + " 평균 : " + avg + " pass 여부 : " + result );
		}
		
	}

}
