package day17;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class WordController {
	//protected HashMap<String, String> map = new HashMap<>();

	protected Map<String, List<String>> sWord = new HashMap<>();
	
	public void addWord() {
		// 기본단어 5가지 ㅜ가
		
		
	}

	public void insertWrod(Scanner scan) {
		// 단어 등록
		System.out.println("단어>");
		String sword = scan.next();
		List<String> mean = new ArrayList<String>();
		
		while(true) {
			System.out.println("뜻 입력>");
			System.out.println();
			String str = scan.next();
			
			mean.add(str);
			
			sWord.put(sword, mean);
			
			System.out.println("계속 뜻 입력(y/n)");
			String yn = scan.next();
			
			if(yn.equals("y")) {
				break;
			}
		}
		
		System.out.println(sWord);
		
		
	}

	public void modifyWrod(Scanner scan) {
		// 단어 수정 => set이 없음
		System.out.println("수정할 단어>");
		String word = scan.next();
		if(sWord.containsKey(word)==false) {
			System.out.println("수정할 단어가 없습니다.");
			return;
		}
		
		for(int i=0; i< sWord.get(word).size();i++) {
			System.out.println((i+1) + ":"+sWord.get(word).get(i));
		}
		System.out.println("수정할 뜻 번호 입력>");
		int index=scan.nextInt();
		
		List<String> mean = new ArrayList<>();
		sWord.get(word).remove(index-1);
		
		System.out.println("수정된 뜻 입력");
		String str = scan.next();
		sWord.get(word).add(str);
		
		System.out.println("수정완료!!");
		
		
	}

	public void printWrod(Scanner scan) {
		// 전체 단어 출력
		System.out.println("--단어장--");
		int cnt=0;
		for(String s : sWord.keySet()) {
			cnt++;
			System.out.println(cnt +"."+s+"."+sWord.get(s));
			
		}
		
		
	}

	public void deleteWrod(Scanner scan) {
		// 단어 삭제
		System.out.println("삭제할 단어>");
		String wrod = scan.next();
		if(sWord.remove(wrod)==null) {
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
		if(sWord.containsKey(word)) {
			System.out.println("--검색결과--");
			System.out.println(word+":"+sWord.get(word));
			return;
		}
		System.out.println("검색결과가 없습니다.");
		
	}

	public void createFile() throws IOException {
		// TODO Auto-generated method stub
		
		String fileName = "C:\\web_0826_ljh\\memo\\word.txt";
		
		FileWriter fw = new FileWriter(fileName);
		for(String s : sWord.keySet()) {
			List<String> data = sWord.get(s);
			String str =s +":";
			for(String d : data) {
				str = str + d+",";
			}
			
			fw.write(str+"\n");
			fw.write("I/O Test File Output!!\n");
		}
		fw.close();
		System.out.println("파일 저장 완료");
		
		
	}
}
