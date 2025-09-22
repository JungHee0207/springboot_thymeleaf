package day04;

import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		// 가위바위보 게임
		/*
		 * 컴퓨터와 유저가 가위바위보 게임을 진행
		 * 가위 = 0, 바위=1, 보=2
		 * 컴퓨터도 랜덤으로 012 중 선택
		 * ex) 
		 * com = 0 / me = 0
		 * com(가위) / me(가위) => 무승부
		 * com = 0 / me = 2
		 * com(가위) / me(보) => me 패배!!
		 * 
		 */
		
		
		String choice[] = new String[] {"가위","바위","보"};
		// user 입력값은 0~2 사이의 값만 가능
		System.out.println("가위 바위 보 게임 시작>");
		
		while(true) {
			int comNum = (int)(Math.random() *3);		//0 1 2
			System.out.println("컴퓨터 결정 완료!!" + comNum + " " + choice[comNum]);
			
			Scanner scan = new Scanner(System.in);
			System.out.println("가위(0) 바위(1) 보(2) 종료(3) 중 선택");
			int myNum = scan.nextInt();
			System.out.println("user 결정 완료!!" + myNum + " " + choice[myNum]);
			
			
			// 승패 비교
			if(myNum < 0|| myNum >2) {
				System.out.println("입력 오류 입니다");
				continue;
			}
			
			if(myNum ==3) {
				System.out.println("종료 합니다.");
				return;
			}
			
			String result = "";
			if(comNum == myNum) {
				result = "무승부";
				
			}else {
				if(myNum == 0) {//가위
					result = (comNum == 2)?"승":"패";
					
				}else if(myNum == 1) {//바위
					result = (comNum == 0)?"승":"패";
				}else {
					result = (comNum == 1)?"승":"패";
				}
			}
		
		
			// 출력
			System.err.println("Com("+choice[comNum]+") / User(" + myNum + ") " + result);
			
			
		}
		
		/*
		Scanner scan = new Scanner(System.in);
		String choice[] = new String[] {"가위","바위","보"};
		int inPut;
		int com;
		
		int cnt=0;
		
		while(true) {
			
			System.out.println("가위=0, 바위=1, 보=2 를 선택 하세요");
			inPut = scan.nextInt();
			
			if(inPut < 0|| inPut > 2) {
				System.out.println("가위바위보 범위를 초과 했습니다.");
				continue;
			}
			
			com = (int)(Math.random() *3);
			
			System.out.println(com);
			if(inPut == com) {
				System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => 무승부");
			}else if(inPut == 0){
				switch(com) {
				case 1:
					System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => me 패배");
					break;
				case 2:
					System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => me 승");
					break;
				}
			}else if(inPut == 1) {
				switch(com) {
				case 0:
					System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => me 승");
					break;
				case 2:
					System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => me 패배");
					break;
				}
			}else {
				switch(com) {
				case 0:
					System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => me 패배");
					break;
				case 1:
					System.out.println("com(" +choice[com]+") / me(" +choice[inPut] + ") => me 승");
					break;
				}
			}
			cnt++;
			if(cnt == 10) break;
			
		}
		
		System.out.println("게임을 종료 합니다.");
		*/
	}

}
