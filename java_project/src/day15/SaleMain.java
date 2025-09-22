package day15;

import java.util.Scanner;

import day10.Product;

public class SaleMain {

	public static void main(String[] args) {
		// Sale 클래스 생성 => 제네릭으로 생성
		/*
		 * main
		 * 1.메뉴추가|2.메뉴보기|3.제품주문|4.주문내역보기|5.종료
		 */
		Scanner scan = new Scanner(System.in);
		SaleController sc = new SaleController();
		
		int menu = 0;
		
		sc.addMenu();
		
		while(true) {
			System.out.println("1.메뉴추가|2.메뉴보기|3.제품주문|4.주문내역보기|5.종료");
			System.out.println("선택>");
			menu = scan.nextInt();
			if(menu ==5) {
				System.out.println("종료");
				break;
			}
			
			switch(menu) {
			// 메뉴 추가
			case 1: sc.add(scan); break;
			// 메뉴보기
			case 2: sc.print(); break;
			// 제품주문
			case 3: sc.order(scan); break;
			// 주문내역보기
			case 4: sc.orderPrint(); break;
			case 5: break;
			default:
				System.out.println("메뉴 선택이 잘못 되었습니다.");
			}
		}
		
		
		
		/*
		Scanner scan = new Scanner(System.in);
		SaleController sc = new SaleController();
		
		
		Product[] menu = new Product[5];
		menu[0] = new Product("김밥", 3500);
		menu[1] = new Product("라면", 4000);
		menu[2] = new Product("떡볶이", 3000);
		menu[3] = new Product("볶음밥", 5500);
		menu[4] = new Product("라볶이", 4500);
		
		sc.defaultMenu();
		
		while(true) {
			System.out.println("1.메뉴추가|2.메뉴보기|3.제품주문|4.주문내역보기|5.종료");
			int num = scan.nextInt();
			if(num<=0 || num > 5) {
				System.out.println("메뉴 선택이 잘못 되었습니다.");
				continue;
			}
			
			switch(num) {
			// 메뉴 추가
			case 1: sc.menuAdd(scan); break;
			// 메뉴보기
			case 2: sc.menuList(); break;
			// 제품주문
			case 3: sc.order(scan); break;
			// 주문내역보기
			case 4: sc.orderList(); break;
			// 종료
			case 5: System.out.println("종료 합니다."); return;
			default : System.out.println("잘못된 메뉴 입니다.");
			}
			
		}
		*/

	}

}
