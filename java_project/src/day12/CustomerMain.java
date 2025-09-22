package day12;

import java.util.Scanner;

public class CustomerMain {

	public static void main(String[] args) {
		// 백화점 고객
		/*
		 * - 일반고객 / Gold 고객(할인) / VIP 고객(할인)
		 * 
		 * 고객 => Customer
		 * - 멤버변수 : 
		 * 고객ID : int customerID
		 * 고객이름 : String customerName
		 * 고객등급 : String customerGrade
		 * 보너스포인트 : int bonusPoint
		 * 적립비율 : double bonusRatio
		 * 
		 * - 기본 customerGrade = Silver
		 * - bonusRatio = 0.01 => 구매금액의 1%적립
		 * 
		 * - 메서드
		 * 1. 보너스 적립 계산 메서드(calcPrice)
		 * - 구매금액의 적립 보너스를 계산 => bonusPoint 구매시 적립 누적
		 * - 보너스 적립, 할인여부도 체크해서 금액을 리턴
		 * 
		 * 2. 출력메서드
		 * - 홍길동 님은 VIP 고객이며, 현재 보너스 포인트는 1000점입니다.
		 * - 전담 상담사는 짱구이고, 번호는 111입니다.  <-- VIP만
		 * 
		 * 등급
		 * Silver(기본) / Gold / VIP
		 * - Silver 등급
		 *  - 제품을 구입할 때 0% 할인 / 포너스 포인트는 1% 적립
		 * 
		 * - Gold 등급
		 *  - 제품을 구입할 때 10% 할인 / 보너스 폰인트는 2%적립
		 *  
		 * - VIP
		 *  -제품을 구입할 때 10% 할인 / 보너스 폰인트는 3%적립
		 *  - 전담 상담사 멤버변수 추가(agentName, agent Num)
		 *  
		 * Customer => Silver
		 * 
		 * GoldCustomer extends Customer{
		 * 	기본 메서드 오버라이딩 해서 사용
		 * }
		 * 
		 * VIPCustomer extends Customer{
		 * 	 추가 + 기본 메서드 오버라이딩 해서 사용
		 * }
		 * 
		 */

		// 고객 10명을 추가
		Customer[] customerList = new Customer[10];
		customerList[0] = new Customer(111,"홍길동");
		customerList[1] = new GoldCustomer(222,"이영이");
		customerList[2] = new VIPCustomer(333,"순이",1001,"영이");
		customerList[3] = new Customer(444,"강감찬");
		customerList[4] = new Customer(555,"이순신");
		customerList[5] = new Customer(666,"김짱구");
		customerList[6] = new GoldCustomer(777,"김짱이");
		customerList[7] = new Customer(888,"최순이");
		customerList[8] = new VIPCustomer(999,"김순이",1001,"영이");
		customerList[9] = new GoldCustomer(1000,"박길동");
		
		System.out.println("--할인율과 포인트 계산 출력--");
		
		int price = 100000;
		for(int i=0;i<customerList.length;i++) {
			int salePrice= customerList[i].calcPrice(price);
			System.out.println(customerList[i].customerNmae +" 고객님의 구매금액은 "+ salePrice + " / 보너스포인트 "+
					customerList[i].bonusPoint);
			
		}
		System.out.println();
		System.out.println("-- 고객 정보 리스트 --");
		for(int i=0;i<customerList.length;i++) {
			customerList[i].customerInfo();
		}
		
		System.out.println("--다운케스팅 사용 예시---");
		// 다운케스팅 사용 예시
		// agentNum = 1001(영이)  퇴사 => 1003 (철이)
		for(int i=0;i<customerList.length;i++) {
			Customer c= customerList[i];
		
			if(c instanceof VIPCustomer) {
				VIPCustomer vip = (VIPCustomer)c;
				if(vip.getAgentNum()==1001) {
					vip.setAgentName("철이");
					vip.setAgentNum(1003);
				}
				
			/*
			if(customerList[i].customerGrade == "VIP") {
				VIPCustomer vip = (VIPCustomer)customerList[i];
				if(vip.getAgentNum()==1001) {
					vip.setAgentName("철이");
					vip.setAgentNum(1003);
					customerList[i].customerInfo();
				}
			}
			*/
			}
		}
		
		System.out.println();
		System.out.println("--VIP 고객 정보 리스트 --");
		for(int i=0;i<customerList.length;i++) {
			if(customerList[i].customerGrade=="VIP") {
				customerList[i].customerInfo();
			}
			
		}
		
}
/*
	// 출력 메서드
	public void print(Customer cu) {
		cu.print();
	}
	
	// 보너스 포인트 적립 메서드
	public Double calcPrice(Customer cu, int amt) {
		cu.setBonusPoint(cu.getBonusPoint() + (int)(cu.getBonusRatio()*amt));
		
		if(cu instanceof VIPCustomer) {
			VIPCustomer vip = (VIPCustomer)cu;
			return vip.getDiscountRatio() * amt;
		}else if(cu instanceof GoldCustomer) {
			GoldCustomer gold = (GoldCustomer)cu;
			return gold.getDiscountRatio() * amt;
		}else { 
			return 0.0;
		
		}
	}
	*/
}
/*


class VIPCustomer extends Customer{
	private String agentName="홍길동";
	private String agentNum="123-1234-1234";
	private double discountRatio=0.1;
	public VIPCustomer() {}
	public VIPCustomer(String agentName, String agentNum, double discountRatio) {
		super();
		this.agentName = agentName;
		this.agentNum = agentNum;
		this.discountRatio = discountRatio;
	}
	
	public void print() {
		//홍길동 님은 VIP 고객이며, 현재 보너스 포인트는 1000점입니다.
		String str = super.getCustomerName() +"님은 " + super.getCustomerGrade() + " 고객이며, 현재 보너스 포인트는"+ 
		             super.getBonusPoint() +"점 입니다.";
		System.out.println(str);
		System.out.println("전담 상담사는 " + agentName + "이고, 번호는 " + agentNum +" 입니다.");
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getAgentNum() {
		return agentNum;
	}
	public void setAgentNum(String agentNum) {
		this.agentNum = agentNum;
	}
	public double getDiscountRatio() {
		return discountRatio;
	}
	public void setDiscountRatio(double discountRatio) {
		this.discountRatio = discountRatio;
	}
	@Override
	public String toString() {
		return "VIPCustomer [agentName=" + agentName + ", agentNum=" + agentNum + ", discountRatio=" + discountRatio
				+ "]";
	}
}


class GoldCustomer extends Customer{
	private double discountRatio=0.1;

	public GoldCustomer() {
	}

	public GoldCustomer(double discountRatio) {
		this.discountRatio = discountRatio;
	}
	
	public void print() {
		//홍길동 님은 VIP 고객이며, 현재 보너스 포인트는 1000점입니다.
		String str = super.getCustomerName() +"님은 " + super.getCustomerGrade() + " 고객이며, 현재 보너스 포인트는"+ 
		             super.getBonusPoint() +"점 입니다.";
		System.out.println(str);
				
	}

	public double getDiscountRatio() {
		return discountRatio;
	}

	public void setDiscountRatio(double discountRatio) {
		this.discountRatio = discountRatio;
	}

	@Override
	public String toString() {
		return "GoldCustomer [discountRatio=" + discountRatio + "]";
	}
	
	
	
}

class Customer{
	/*
	* 고객ID : int customerID
	 * 고객이름 : String customerName
	 * 고객등급 : String customerGrade
	 * 보너스포인트 : int bonusPoint
	 * 적립비율 : double bonusRatio
	 * */
	/*
	private int customerID;
	private String customerName;
	private String customerGrade;
	private int bonusPoint;
	private double bonusRatio;
	
	public Customer() {}

	public Customer(int customerID, String customerName, String customerGrade, int bonusPoint, double bonusRatio) {
		super();
		this.customerID = customerID;
		this.customerName = customerName;
		this.customerGrade = customerGrade;
		this.bonusPoint = bonusPoint;
		this.bonusRatio = bonusRatio;
	}

	public void print() {
		//홍길동 님은 VIP 고객이며, 현재 보너스 포인트는 1000점입니다.
		String str = customerName+"님은 Silver 고객이며, 현재 보너스 포인트는"+ bonusPoint +"점 입니다.";
		System.out.println(str);
				
	}
	
	public int getCustomerID() {
		return customerID;
	}

	public void setCustomerID(int customerID) {
		this.customerID = customerID;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerGrade() {
		return customerGrade;
	}

	public void setCustomerGrade(String customerGrade) {
		this.customerGrade = customerGrade;
	}

	public int getBonusPoint() {
		return bonusPoint;
	}

	public void setBonusPoint(int bonusPoint) {
		this.bonusPoint = bonusPoint;
	}

	public double getBonusRatio() {
		return bonusRatio;
	}

	public void setBonusRatio(double bonusRatio) {
		this.bonusRatio = bonusRatio;
	}

	@Override
	public String toString() {
		return "Customer [customerID=" + customerID + ", customerName=" + customerName + ", customerGrade="
				+ customerGrade + ", bonusPoint=" + bonusPoint + ", bonusRatio=" + bonusRatio + "]";
	}
	
	
}
*/
