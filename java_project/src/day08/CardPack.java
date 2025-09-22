package day08;

import java.util.Arrays;

public class CardPack {
	/*
	 * 카드 클래스를 52장 묶은 pack
	 * ♥A~♥K, ◆A~◆K,♣A~♣K,♥A~♥K
	 * - 총 카드수 52장의 한묶음 (배열)
	 * - 맴버변수 : 총 52장의 카드 담을수 있는 배열
	 * 
	 * 메서드()
	 * - 카드 출력 (Card => print())
	 * - 카드 섞는 기능
	 * - 카드를 한장 빼내는 기능
	 * 
	 * 생성자
	 * 
	 */
	
	private Card[] pack = new Card[52];
	private int cnt=0;		// 번지 역할을 하는 변수
	//private int point=52;	// card 최종 위치
	
	public Card[] getPack() {
		return pack;
	}

	public void setPack(Card[] pack) {
		this.pack = pack;
	}

	// 52장의 카드가 생성
	public CardPack() {
		// pack => Card 객체를 담을 수 있는 배열 생성
		// pack에 Card 객체가 52장 생성(new)되어 담아야 
		// 숫자 : 
		// 모양  ♥, ◆, ♣, ♠
		
		String s ="";
		for(int i=1;i<=4;i++) {
			
			switch (i){
			case 1:
				s="♥";
				break;
			case 2:
				s="◆";
				break;
			case 3:
				s="♣";
				break;
			case 4:
				s="♠";
				break;
			}
			
			for(int j=1;j<=13;j++) {
				Card c = new Card();
				c.setNum(j);
				c.setShape(s);
				pack[cnt]=c;
				cnt++;
			}
		}
		/*
		for(int i=0;i< pack.length; i++) {
			Card c = new Card();
			if((i+1)%13 != 0) {
				c.setNum((i+1)%13);
			}else {
				c.setNum(13);
			}
			switch ((int)((i+1)/13)){
			case 0:
				c.setShape("♥");
				break;
			case 1:
				c.setShape("◆");
				break;
			case 2:
				c.setShape("♣");
				break;
			case 3:
				c.setShape("♠");
				break;
			}
			pack[i] = c;
		}
		*/
		
	}
	
	// 카드 출력
	public void Print() {
		
		for(int i=0; i<pack.length;i++) {
			Card c = new Card();
			c = pack[i];
			c.print();
			if((1+i)%13 == 0) {				
				System.out.println();
			}			
		}
	}
	// 카드 썩는 기능
	public void shuffle() {
		
		for(int i=0; i<pack.length;i++) {
			
			int random = (int)(Math.random()*pack.length);
			// 교환
			Card tmp = pack[i];
			pack[i]=pack[random];
			pack[random] =tmp;
		}
	}
	
	// 최종 카드 카드 빼기
	// 하나씩 나눠주는 기능
	// 리턴 타입 :Card
	public Card pick() {
		if(cnt == 0) {
			System.out.println("남은 카드가 없습니다.");
			return null;
		}
		cnt--;
		return pack[cnt];
	}
	
	// 초기화 : 카드 회수 기능 cnt를 다시 52로 회복(섞기)
	public void init() {
		cnt = 52;
		shuffle();
	}
	
}
