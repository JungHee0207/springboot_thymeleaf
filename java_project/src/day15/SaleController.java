package day15;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class SaleController {
	// 멤버변수로 메뉴에 대한 List
	private List<Sale<String, Integer>> menu = new ArrayList<>();
	 
	// 멤버변수로 주문에 대한 List
	private List<Order<String, Integer>> order = new ArrayList<>(); 
	
	
	public void menuAdd(Scanner scan) {
		
		System.out.println("--메뉴입력--");
		System.out.println("제품명 입력>");
		String product = scan.next();
		System.out.println("제품 금액 입력>");
		int num = scan.nextInt();
		
		menu.add(new Sale<String, Integer>(product, num));
		System.out.println(menu);
	}
	
	public void defaultMenu() {
		menu.add(new Sale<String, Integer>("라면", 4000));
		menu.add(new Sale<String, Integer>("김밥", 3500));
		menu.add(new Sale<String, Integer>("떡볶이", 3000));
		menu.add(new Sale<String, Integer>("볶음밥", 5500));
		menu.add(new Sale<String, Integer>("라볶이", 4500));
	}

	public void menuList() {
		// TODO Auto-generated method stub
		for(int i=0;i<menu.size();i++) {
			System.out.println((i+1)+":"+menu.get(i).toString());
		}
	}
/*
	public void order(Scanner scan) {
		// TODO Auto-generated method stub
		System.out.println("주문 번호 입력>");
		int num = scan.nextInt();
		if(num<=0||num>menu.size()) {
			System.out.println("주문번호가 잘못 되었습니다.");
			return;
		}
		String str = menu.get(num-1).getMenu();
		int price =  menu.get(num-1).getPrice();
		System.out.println("수량 입력>");
		int count = scan.nextInt();
		
		order.add(new Order<String, Integer>(str,price,count));
		
		System.out.println(order);
		
	}
	*/

	public void orderList() {
		// 주문내역
		// TODO Auto-generated method stub
		for(int i=0;i<order.size();i++) {
			System.out.println((i+1)+":"+order.get(i).toString());
		}
		
	}
	
	public void addMenu() {
		// 메뉴 미리 추가
		menu.add(new Sale<String, Integer>("라면", 4000));
		menu.add(new Sale<String, Integer>("김밥", 3500));
		menu.add(new Sale<String, Integer>("떡볶이", 3000));
		menu.add(new Sale<String, Integer>("볶음밥", 5500));
		menu.add(new Sale<String, Integer>("라볶이", 4500));
		
	}

	public void add(Scanner scan) {
		// TODO Auto-generated method stub
		System.out.println("메뉴 >");
		String menu = scan.next();
		System.out.println("가격 >");
		int price = scan.nextInt();
		
		Sale<String, Integer> s = new Sale<String, Integer>(menu,price);
		
		this.menu.add(s);
		
		System.out.println("메뉴 추가 완료");
	}

	public void print() {
		// TODO Auto-generated method stub
		System.out.println("-- 전체 메뉴출력--");
		int cnt=0;
		for(Sale<String, Integer> s :menu) {
			//sum += s.getPrice();
			System.out.println(cnt+"."+s);
			cnt++;
		}
	}
	

	public void orderPrint() {
	// TODO Auto-generated method stub
		System.out.println("-- 주문 내역 출력--");
		int cnt=0;
		int sum=0;
		for(Order<String, Integer> s :order) {
			sum += s.getPrice();
			System.out.println(cnt+"."+s);
			cnt++;
		}
		
		System.out.println("----------");
		System.out.println("전체 주문 금액:" + sum);
		System.out.println();
	}

	public void order(Scanner scan) {
		// 주문
		/* 메뉴와 수량을 입력받아 menuList에서 메뉴의 가격을 찾아와
		 * order 메뉴 / 수량  total 값을 저장 
		 * */
		print();
		System.out.println("-----------");
		System.out.println("주문메뉴 > ");
		int menuNum = scan.nextInt();
		System.out.println("수량 >");
		int count = scan.nextInt();
		
		Sale<String, Integer> s = menu.get(menuNum-1);
		
		Order<String, Integer> o = new Order<String, Integer>(s, count);
		order.add(o);
		System.out.println("주문완료!");

	}
	


	
}
