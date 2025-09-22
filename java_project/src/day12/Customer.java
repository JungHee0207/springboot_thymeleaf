package day12;

public class Customer {
	/*
	 *   고객ID : int customerID
	 * 고객이름 : String customerName
	 * 고객등급 : String customerGrade
	 * 보너스포인트 : int bonusPoint
	 * 적립비율 : double bonusRatio

	 */
	// 멤버변수 선언
	protected int customerID;
	protected String customerNmae;
	protected String customerGrade;
	protected int bonusPoint;
	protected double bonusRatio;
	
	
	// 생성자
	public Customer() {	}
	public Customer(int customerID, String customerName) {
		this.customerID = customerID;
		this.customerNmae=customerName;
		this.customerGrade="Silver";
		this.bonusRatio=0.01;
	}
	
	// silver 등급만 처리
	// 1. 보너스 적립 계산 메서드(calcPrice)
	// 리턴 타입 : 할인율을 적용한 구매금액(int) / 매개변수 : int price
	public int calcPrice(int price) {
		int point = (int)(price * bonusRatio);
		this.bonusPoint += point;
		// 실버 등급은 할인율이 없음.
		return price;
	}
	
	// 2. 출력메서드
	// - 홍길동 님은 VIP 고객이며, 현재 보너스 포인트는 1000점입니다.
	public void customerInfo() {
		System.out.print(customerNmae+ "님은 "+ customerGrade + " 고객이며,");
		System.out.println("보너스 포인트는 " + bonusPoint + "점 입니다.");
	}
	
}
