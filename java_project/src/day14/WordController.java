package day14;

import java.util.HashMap;
import java.util.Scanner;

public class WordController {
	
	protected HashMap<String, String> map = new HashMap<>();

	public void addWord() {
		// 기본단어 5가지 ㅜ가
		map.put("메론", "Melon");
		map.put("사과", "Apple");
		map.put("귤", "Tangerine");
		map.put("수박", "Watermelon");
		map.put("참외", "Oriental melon");
		
	}

	public void insertWrod(Scanner scan) {
		// 단어 등록
		System.out.println("단어>");
		String word = scan.next();
		System.out.println("뜻>");
		System.out.println();
		String mean = scan.next();
		
		map.put(word, mean);
		System.out.println("단어추가 완료!!");
		
	}

	public void modifyWrod(Scanner scan) {
		// 단어 수정 => set이 없음
		System.out.println("수정할 단어>");
		String word = scan.next();
		if(map.remove(word)==null) {
			System.out.println("수정할 단어가 없습니다.");
			return;
		}
		System.out.println("수정할 뜻>");
		String mean = scan.next();
		map.put(word, mean);
		System.out.println("수정완료!!");
		
		
	}

	public void printWrod(Scanner scan) {
		// 전체 단어 출력
		System.out.println("--단어장--");
		int cnt=0;
		for(String s : map.keySet()) {
			cnt++;
			System.out.println(cnt +"."+s+"."+map.get(s));
			
		}
		
		
	}

	public void deleteWrod(Scanner scan) {
		// 단어 삭제
		System.out.println("삭제할 단어>");
		String wrod = scan.next();
		if(map.remove(wrod)==null) {
			System.out.println("삭제할 단어가 없습니다.");
			return;
		}
		System.out.println("삭제가 완료 되었습니다.");
	}

	public void searchWrod(Scanner scan) {
		// 단어 검색
		System.out.println("검색단어>");
		String word = scan.next();
		// containsKey : key가 map에 존재하는지 확인 : true / false
		if(map.containsKey((word))) {
			System.out.println("--검색결과--");
			System.out.println(word+":"+map.get(word));
			return;
		}
		System.out.println("검색결과가 없습니다.");
		
	}
	
	
/*
	// 메뉴 선택
	public int menu(Scanner scan) {
		int result = 0;
		while(result ==0) {
			try {
				
				System.out.println("--아래 메뉴를 선택하세요");
				System.out.println("1.단어등록 | 2. 단어검색|3.단어수정|4.단어 출력(전체)|5.단어삭제|6.종료");
				result = scan.nextInt();
				
			} catch (Exception e) {
				// TODO: handle exception
				System.err.println("입력값이 잘못 되었습니다.");
				scan.nextLine();
			}
		}
		return result;
	}
	
	// 1.단어등록
	public void wordAdd(Scanner scan) {
		
		System.out.println("단어를 입력하세요!");
		String word = scan.next();
		System.out.println("단어 설명을 입력하세요!");
		String desc = scan.next();
		
		map.put(word, desc);
		System.out.println("단어가 입력 되었습니다.");
		
	}
	
	// 2.단어검색
	public void wordSearch(Scanner scan) {
		System.out.println("검색할 단어를 입력하세요");
		String word = scan.next();
		String desc = map.get(word);
		
		if(desc == null) {
			System.out.println("검색된 단어가 없습니다.");
			return;
		}
		
		System.out.println(word + ":" + desc);
	}
	
	// 3. 단어수정
	public void wordUpdate(Scanner scan) {
		System.out.println("기존 단어를 입력하세요");
		String word = scan.next();
		String desc = map.get(word);
		
		if(desc == null) {
			System.out.println("검색된 단어가 없습니다.");
			return;
		}
		System.out.println("변경할 단어를 입력하세요");
		String desc1 = scan.next();
		map.replace(word, desc, desc1);
	}
	
	// 4. 단어 출력
	public void print(Scanner scan) {

		for(String s : map.keySet()) {
			// s는 하나의 key
			String value = map.get(s);
			
			System.out.println(s.toString()+":"+ map.get(s));
		}
		
		
	}
	
	// 5. 단어 삭제
	public void delete(Scanner scan) {
		System.out.println("기존 단어를 입력하세요");
		String word = scan.next();
		String desc = map.get(word);
		
		if(desc == null) {
			System.out.println("검색된 단어가 없습니다.");
			return;
		}
		
		map.remove(word);
		System.out.println("단어가 삭제 되었습니다.");
	}
	
	*/
}
