package day14;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ListEx02 {

	public static void main(String[] args) {
		/*
		 * 숫자를 입력 받아서 입력받은 숫자로 list 생성
		 * 출력 => 전체 합계 출력
		 * 
		 * ex) 입력 > 45,78,98,68, ... enter
		 * split "," => String[]
		 * 숫자로 변환하여 => ArrayList<Integer>
		 * 합계 출력
		 */

		Scanner scan = new Scanner(System.in);
		String str = "45,78,98,68,88";
		String[] num = str.split(",");
		List<Integer> list = new ArrayList<>();
		
		int[] s = new int[num.length];
		
		System.out.println("-- 숫자를 입력하세요 --");
		//str=scan.next();
		
		
		int sum =0;
		System.out.println("--향상된for--");
		for(String n: num) {
			int number = Integer.parseInt(n);
			list.add(number);
			sum += number;
		}
		/*
		System.out.println("--for--");
		for(int i=0;i<num.length;i++) {
			list.add(Integer.valueOf(num[i]));
			sum += Integer.valueOf(num[i]);
		}
		*/
		
		System.out.println("--list copy--");
		//list = Arrays.asList(Integer.valueOf(sp));
		
		System.out.println(list);
		System.out.println(sum);
		
		scan.close();
		
	}

}
