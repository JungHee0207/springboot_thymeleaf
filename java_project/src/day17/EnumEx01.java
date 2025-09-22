package day17;

import java.util.Scanner;

enum Category{
	// 상품 카테고리
	FOOD(0.1),		// 식품 : 10%
	CLOTHING(0.08),	// 의류 : 8%
	ELETRONICS(0.15);	// 전자제품:15%
	
	private final double vatRate;
	
	Category(double vatRate){
		this.vatRate = vatRate;
	}

	public double getVatRate() {
		return vatRate;
	}
	
}

public class EnumEx01 {

	public static void main(String[] args) {
		// 물건의 객체를 생성하고, 물건의 정보를 출력
		
		Product p = new Product("맥북프로", Category.ELETRONICS, 2000000);
		System.out.println(p);
		System.out.println("정가:"+p.getPriceWithVAT());
		
		Product p2 = new Product("가을 자켓", Category.CLOTHING, 100000);
		System.out.println("정가:"+p2.getPriceWithVAT());
		
		
		/*
		Product pd = new Product();
		Scanner scan = new Scanner(System.in);
		
		while(true) {
			System.out.println("--상품 종류를선택--");
			int count =1;
			for(Category c :Category.values()) {
				System.out.println(count + ":" + c);
				count++;
			}
			
			String str = scan.next();
			
			Category ct = Category.valueOf(str);
			
			System.out.println("상품이름 입력");
			String name = scan.next();
			
			System.out.println("상품 가격 입력");
			int price = scan.nextInt();
			
			
			pd = new Product(name,ct , price);
			
			System.out.println(pd);
		}
		
		*/
		
	}

}

// 상품 클래스 : name, Category, price(원가)
class Product{
	private String name;
	private Category category;
	private int price;
	//private double tax;
	
	
	
	
	
	public Product() {}


	public Product(String name, Category category, int price) {
		super();
		this.name = name;
		this.category = category;
		this.price = price;
		
	}

	// 부가세 포함 가격 계산 메서드
	public int getPriceWithVAT() {
		double vat = price * category.getVatRate();
		return (int)(price + vat);
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", category=" + category + ", price=" + price + "]";
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Category getCategory() {
		return category;
	}


	public void setCategory(Category category) {
		this.category = category;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}

	
/*
	@Override
	public String toString() {
		return "[name=" + name + ", category=" + category + ", price=" + price + ", tax=" + tax + "]";
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public Category getCategory() {
		return category;
	}


	public void setCategory(Category category) {
		this.category = category;
	}


	public int getPrice() {
		return price;
	}


	public void setPrice(int price) {
		this.price = price;
	}


	public double getTax() {
		return tax;
	}


	public void setTax(double tax) {
		this.tax = tax;
	}
	*/
	
	
	
}
