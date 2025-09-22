package day14;

import java.util.Scanner;

public class MapEx01 {

	public static void main(String[] args) {
		// map을 활용한 단어장 프로그램 작성
		/*
		 * 1.단어등록 | 2. 단어검색|3.단어수정|4.단어 출력(전체)|5.단어삭제|6.종료
		 * WordController 생성하여 Map을 멤버변수로 선언하여
		 * 메서드로 구현
		 * 기본단어 5가지 등록(미리 등록)
		 * 
		 * 기본적인 CRUD
		 * 
		 */
		
		Scanner scan = new Scanner(System.in);
		WordController wc = new WordController();
		
		wc.addWord();
		
		int menu = 0;
		
		do {
			System.out.println(" 1.단어등록 | 2. 단어검색|3.단어수정|\n"+
								"4.단어 출력(전체)|5.단어삭제|6.종료");
			menu = scan.nextInt();
			
			switch(menu){
				case 1: wc.insertWrod(scan); break;
				case 2: wc.searchWrod(scan); break;
				case 3: wc.modifyWrod(scan); break;
				case 4: wc.printWrod(scan); break;
				case 5: wc.deleteWrod(scan); break;
				case 6: System.out.println("종료");; break;
				default: System.out.println("");
			}
		}while(true);
		
		/*
		
		int menu =0;
		while(menu != 6) {
			menu = wc.menu(scan);
			if(menu == 6) {
				System.out.println("종료합니다.");
				break;
			}
			
			switch(menu) {
			case 1 : wc.wordAdd(scan); break;
			case 2 : wc.wordSearch(scan); break;
			case 3 : wc.wordUpdate(scan); break;
			case 4 : wc.print(scan); break;
			case 5 : wc.delete(scan); break;
			default : System.out.println("메뉴가 잘못 되었습니다.");
			}
		}
		*/
		
		
	}

}
