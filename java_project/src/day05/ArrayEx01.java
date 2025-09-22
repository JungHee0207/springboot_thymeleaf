package day05;

import java.util.Scanner;

public class ArrayEx01 {

	public static void main(String[] args) {
		// 파일명을 저장하고 있는 배열이 주어졌을 때
		// 검색어를 입력하면 해당 검색어를 포함하고 있는 파일을 출력
		// 검색 결과 없다면 => 일치하는 항목이 없습니다. 출력
		 String[] fileName = {
				 "이것이자바다.java","java의 정석.java","Array.txt",
				 "array.java","String.png","StringMethod.jpg",
				 "ArrayMethod.java","method.png","javaMethod.jpg"
		 };
		 
		 // 대소문자 구분없 검색어 출력
		 // 1. 검색어를 입력 받기
		 Scanner scan = new Scanner(System.in);
		 System.out.println("-- 검색어를 입력하세요 --");
		 
		 // 문자열 속에 단어가 포함되어 있는지 확인 => contails
		 // 소문자 변환 toLowerCase();
		 
		 String sear = scan.next().toLowerCase();
		 //System.out.println(fileName[0].toUpperCase().indexOf(sear));
		 int chk = 0;
		 
		 for(int i = 0; i<fileName.length;i++) {
			 if(fileName[i].toLowerCase().contains(sear.toLowerCase())) {
				 System.out.println(fileName[i]);
				 chk++;
			 }
		 }
		 
		 if(chk==0) {
			 System.out.println("일치하는 항목이 없습니다.");
		 }
		 
	}

}
