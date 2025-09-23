package hamburgerStore;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Manager {
	
	public List<Ingredient> managerMain(Scanner scan, List<Ingredient> list){
		System.out.println("==관리자 메뉴를 선택하세요==");
		System.out.println("1.재료 등록 / 2.결산");
		int index = scan.nextInt();
		
		switch (index) {
		case 1: ingredientInsert(scan, list); break;
		case 2: Settlement(list); break;
		default :
			System.out.println("관리자 메뉴를 잘못 선택했습니다.");
		}
		
		scan.nextLine();
		return list;
	}
	
	
	// 재료 등록
	public List<Ingredient> ingredientInsert(Scanner scan, List<Ingredient> list) {
		
		while(true) {
			System.out.println("===원자재 등록===");
			System.out.println("재료명 입력 >");
			String name = scan.next();
			System.out.println("구매원가>");
			int cost = scan.nextInt();
			System.out.println("판매가>");
			int sale = scan.nextInt();
			System.out.println("구매 개수>");
			int count = scan.nextInt();
			System.out.println("1.재료, 2.음료수");
			int kind = scan.nextInt();
			
			list.add(new Ingredient(name,cost,sale, count,kind));
			System.out.println("종료(n)");
			if(scan.next().toLowerCase().equals("n")) {
				break;
			}
			scan.nextLine();
		}
		return list;
	}
	
	// 결산 조회
	public void Settlement(List<Ingredient> list) {
		System.out.println("구매/판매 내역");
		int sum =0;			// 총 구매금액
		int saleSum = 0;	// 총 판매금액
		
		for(Ingredient i : list) {
			String str = "";
			str = i.getName() +" : 구매원가 :" + i.getCost() + 
				 "재고수량:"+ i.getCount() +  " 구매금액:" + i.getCost() *i.getCount()+
				 "판매수량:" + i.getSaleCount()+ "판매금액:" + i.getSale()*i.getSaleCount();
			sum += i.getCost() *i.getCount();
			saleSum += i.getSale()*i.getSaleCount();
			System.out.println(str);
		}
		int profits=saleSum - sum ;
		
		System.out.println("총 구매금액 :" + sum + " 총 판매금액:" + saleSum + " 당일 수익:" + profits);
		
		String fileName = "hamburgurStore.txt";
		try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
			  String line;
			  int cnt = 0;
	          while ((line = br.readLine()) != null) {
	            	System.out.println(line);
	            	cnt++;
	           }
	          
	          System.out.println("상품 총 :" + cnt + "건 팔렸습니다.");
		 }catch(Exception e) {
			 e.printStackTrace();
		 }
	}
	
	
}
