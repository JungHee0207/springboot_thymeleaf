package day08;

public class ClassEx01 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Tv t = new Tv("LG");
		System.out.println(t);
		
		t.power();
		t.chUp();
		t.chUp();
		t.chUp();
		t.pick();
		t.pick();
		t.chUp();
		t.setCh(19);
		t.chUp();
		t.chUp();
		t.chDown();
		t.chDown();
		t.chDown();
		t.pick();
		t.chDown();
		t.volUp();
		t.pick();
		t.volUp();
		t.volDown();
		t.faverPrint();
		t.pick();
		t.chUp();
		t.pick();
		t.chUp();
		t.pick();
		t.chUp();
		
		t.pick();
		t.chUp();
		t.pick();
		t.faverPrint();
		t.chUp();
		t.pick();
		
		t.faverPrint();
	}

}
