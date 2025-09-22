package day17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class File05 {

	public static void main(String[] args) throws IOException {
		// test.txt 파일을 읽어들여 map 저장
		/*
		 * 명단 출력 / 합계 / 평균 출력
		 * 점수가 80점 이상인 학생의 명단과 총 인원수 출력
		 * 
		 * 읽어들이는 파일은 모두 String
		 * 계산을 위해서는 변환이 필요
		 * Integer.parsInt()
		 * 
		 */

		final String FILENAME = "C:\\web_0826_ljh\\memo\\test.txt";
		BufferedReader br = new BufferedReader(
									new FileReader(FILENAME));
		Map<String, Integer> map = new HashMap<>();
		
		int cnt = 1;
		int sum = 0;
		while(true) {
			String line = br.readLine();	// 한 라인으로 읽어들이기
			if(line == null) {
				break;
			}
			
			
//			String name = line.substring(0, line.indexOf(" "));
//			int score = Integer.parseInt(line.substring(line.indexOf(" ") +1));
			
			String str[] = line.split(" ");
			map.put(str[0], Integer.parseInt(str[1]));
			
			
			
			sum += Integer.parseInt(str[1]);
			cnt++;
		}
		br.close();
		
		System.out.println("--성적표--");
		for(String key : map.keySet()) {
			// s는 하나의 key
			int value = map.get(key);
			sum += value;
			System.out.println(key+ ":"+map.get(key));
		}
		
		System.out.println(" 총 : " + (cnt-1) + "명" );
		System.out.println(" 합계 : " + sum + "점");
		System.out.println(" 평균 : " + (int)sum/cnt+ "점" );
		
		System.out.println("--80점 이상 명단 --");
		cnt =1;
		sum = 0;
		
		for(String key : map.keySet()) {
			// s는 하나의 key
			int value = map.get(key);
			if(value >=80) {
				sum += value;
				System.out.println(key+ ":"+map.get(key));
				cnt++;
			}
		}
		System.out.println(" 총 : " + (cnt-1) + "명" );
		System.out.println(" 합계 : " + sum + "점");
		System.out.println(" 평균 : " + (int)sum/cnt+ "점" );
	}

}
