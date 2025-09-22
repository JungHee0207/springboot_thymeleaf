package day12;

public class VIPCustomer extends Customer {
	private double saleRetio;
	private String agentName;
	private int agentNum;
	
	public VIPCustomer() {}
	public VIPCustomer(int id, String name, int agentNum, String agentName){
		this.customerID=id;
	    this.customerNmae=name;
	    this.agentNum=agentNum;
	    this.agentName=agentName;
	    this.customerGrade="VIP";
	    this.bonusRatio=0.03;
	    this.saleRetio=0.1;
	}
	
	

	@Override
	public int calcPrice(int price) {
		// 부모의 메서드 중 자식이 수정해야될 내용이 있는 메서드만 오버라이드
		// 구매금액의 본인의 비율 만큼 곱해서 보너스 포인트를 누적하고, 구매금액을 리턴
		
		super.calcPrice(price);
		
		return price - (int)(price * this.saleRetio);
	}
	@Override
	public void customerInfo() {
		// 기존내용 그대로 호출
		super.customerInfo();
		System.out.println(" 전담 상담사는 " + agentName + "이고, 번호는 "+ agentNum +"입니다");
	}
	
	public double getSaleRetio() {
		return saleRetio;
	}
	public void setSaleRetio(double saleRetio) {
		this.saleRetio = saleRetio;
	}
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public int getAgentNum() {
		return agentNum;
	}
	public void setAgentNum(int agentNum) {
		this.agentNum = agentNum;
	}
	@Override
	public String toString() {
		return "VIPCustomer [saleRetio=" + saleRetio + ", agentName=" + agentName + ", agentNum=" + agentNum + "]";
	}
	
	
	
	
}
