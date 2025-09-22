package day03;

public class For06 {

	public static void main(String[] args) {
		// 최소 공배수
		// 배수 : 값을 1부터 곱해서 나오는 값.
		/* 10의 배수 : 10 20 30 40 ... 1*10 2*10 3*10
		 * 15의 배수 : 15 30 45 ...    1*15 2*15 3*15
		 * 공배수 : 두수의 공통된 배수 30 60 90 ...
		 */
		
		int num1 = 10;
		int num2 = 15;
		int maxNum = 1;
		
		for(int i = 1;i <= num1 ;i++) {
			for(int j=1;j<=num2 ;j++) {
				if(num1*i == num2*j) {
					System.out.println("최소공배수 = " +num1*i);
					maxNum = 0;
					break;
				}
			}
			if(maxNum == 0) {
				break;
			}
		}
		
		System.out.println("====최소공배수2 ====");
		for(int i = num1;;i=i+num1) {
			if(i%num1==0 && i%num2==0) {
				System.out.println(i);
				break;
			}
		}
	}

}
