package hamburgerStore;

public class Ingredient {
	private String name;		// 재료명
	private int cost;			// 구매 원가
	private int sale;			// 판매가 
	private int count;			// 재고 갯수
	private int saleCount;		// 판매 갯수
	private int kind;			// 1.재료, 2.음료수
	
	public void Ingredient() {}

	public Ingredient(String name, int cost, int sale, int count, int kind) {
		this.name = name;
		this.cost = cost;
		this.sale = sale;
		this.count = count;
		this.saleCount = 0;
		this.kind = kind;
	}
	
	// 판매 금액
	public int costTot(int saleCount) {
		return sale * saleCount;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public int getSale() {
		return sale;
	}

	public void setSale(int sale) {
		this.sale = sale;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getSaleCount() {
		return saleCount;
	}

	public void setSaleCount(int saleCount) {
		this.saleCount = saleCount;
	}

	public int getKind() {
		return kind;
	}

	public void setKind(int kind) {
		this.kind = kind;
	}

	@Override
	public String toString() {
		return "Ingredient [name=" + name + ", cost=" + cost + ", sale=" + sale + ", count=" + count + ", saleCount="
				+ saleCount + ", kind=" + kind + "]";
	}
	
	
	
}
