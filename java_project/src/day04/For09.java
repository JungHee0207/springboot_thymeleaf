package day04;

public class For09 {

	public static void main(String[] args) {
		// 이중 for문 
		/*
		 *  *****	> 한줄에 5개씩 5줄
		 *  *****
		 *  *****
		 *  *****
		 *  *****
		 */
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		/*
		 *  *
		 *  **
		 *  ***
		 *  ****
		 *  *****
		 */
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		/*
		 * *****
		 * ****
		 * ***
		 * **
		 * *
		 */
		System.out.println("=======");
		for(int i=5;i>=1;i--) {
			for(int j=i; j>=1; j--) {
				System.out.print("*");
			}
			System.out.println();
		}
		
		System.out.println("=======");
		for(int i=1;i<=5;i++) {
			for(int j=1; j<=5-i+1; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
	}
}
