package day14;

import java.io.IOException;
import java.util.HashMap;
import java.util.InputMismatchException;
import java.util.Map;
import java.util.Scanner;

public class Map02 {

	public static void main(String[] args) {
		// 과목과 점수를 입력받아 map에 저장
		// 종료 키워드가 나올 때 까지 반복(1=계속 / 0 = 종료)
		// 출력 / 합계 / 평균
		
		Scanner scan = new Scanner(System.in);
		HashMap<String, Integer> map = new HashMap<>();
		
		
		int num = 1;
		int sum = 0;
		while(num !=0) {
			System.out.println("고목/점수 >");
			
			try {
				String subject = scan.next();
				int score = scan.nextInt();
				map.put(subject, score);
				
				System.out.println("1=계속 / 0=종료");
				num= scan.nextInt();
				
				
			} catch (Exception e) {
				// TODO: handle exception
				System.err.println("입력값이 잘못 되었습니다.");
				scan.nextLine();
			}
			
			if(num ==0) {
				break;
			}
		}
		
		for(String key : map.keySet()) {
			System.out.println(key+":"+map.get(key));
			sum += map.get(key);
		}
		
		System.out.println("합계:"+sum+"/평균:"+sum/map.size());
		/*
		Map<String, Integer> map = new HashMap<>();
		Scanner scan = new Scanner(System.in);
		Map02 m02 = new Map02();
		
		int key = 1;
		int sum=0;
		
		while(true) {
			System.out.println("-- 계속 수행(1)/ 종료(0)--");
			key = scan.nextInt();
			if(key == 0) {
				System.out.println(map);
				break;
			}
			
			int jum = m02.input(scan, map);
			sum += jum;
			
		}
		double avg = (double)sum/map.size();
		System.out.println(map);
		System.out.println("합계:"+sum+" 평균:"+ avg);
	}
	
	public int input(Scanner scan, Map map) {
		int jum=0;
		String subj="";
		try {
			System.out.println("과목명을 입력>");
			subj=scan.next();
			
			System.out.println("점수 입력>");
			jum = scan.nextInt();
			
		} catch (InputMismatchException e) {
			jum = 0;	
			System.out.println("점수는 숫자를 입력하세요");
			scan.nextLine();	// 버퍼에 남아있는 값 비우는 역할
		}
		map.put(subj, jum);
		return jum;
	}
	*/
	}

}
