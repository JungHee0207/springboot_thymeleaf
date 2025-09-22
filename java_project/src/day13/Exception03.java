package day13;


public class Exception03 {

	public static void main(String[] args) {
		// 0으로 나누었을 때 발생하는 예외 처리
		try {
			
			Exception03 cal = new Exception03();
			
			System.out.println(cal.calc(100,10,'/'));
			System.out.println(cal.calc(100,10,'+'));
			System.out.println(cal.calc(100,200,'*'));
			System.out.println(cal.calc(100,200,'%'));
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		System.out.println(4*0);
		System.out.println(4+0);

		
	}
	
	// 메서드에서 예외 처리 / 예외 넘기기
	/* 두 정수를 입력받고, 연사자를 입력받아
	 * 4칙연산의 결과를 리턴하는 메서드
	 * 매개변수 : 두 정수와 연산자 int num1,int num2, char op
	 * 리턴타입 : double
	 * 
	 * 예외 발생 시키기 : throw new
	 * 연산자가 / % 이고, num2 ==0 이면
	 * num2는 0일 될 수 없습니다.
	 */
	public double calc(int num1,int num2, char op) throws RuntimeException {

			double result=0.0;
			if(num2==0) {
				throw new RuntimeException("num2는 0일 될 수 없습니다.");
			}
			
			switch(op) {
			case '+': result=num1+ num2;  break;
			case '-': result=num1- num2;  break;
			case '%': result=num1% num2;  break;
			case '/': result=num1/ num2;  break;
			case '*': result=num1* num2;  break;
			default : 
				// 예외 발생시키기
				throw new RuntimeException("잘못된 연산자 입니다.");
			}
			
			return result;
			
	}

}
