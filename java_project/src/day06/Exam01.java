package day06;

import java.util.Arrays;
import java.util.Scanner;

public class Exam01 {

	public static void main(String[] args) {
		/*
		 * 숫자를 입력받아 입력 받은 숫자의 합계와 평균을 출력
		 * (0이나 - 숫자를 입력하면 종료)
		 * 출력 : 3+5+4+9 0 = 합, 평균
		 */
		Scanner scan = new Scanner(System.in);
		int num=0, sum=0, count=0;
		// 배열로 입력 받아서 출력
		int[] number=new int[3];
		
		do {
			System.out.println("숫자 입력(0또는 음수면 종료)>");
			num = scan.nextInt();
			if(num<=0) {
				System.out.println("종료 합니다.");
				break;
			}
			
			// 배열의 공간이 남아있는지 확인
			if(number.length == count) {
				// 새로운 배열 생성 => arraycopy
				int[] newNumber = new int[number.length+3];
				System.arraycopy(number, 0, newNumber, 0, number.length);
				number=newNumber;	// 새배열을 기존 배열로 바꿔치기
			}
			number[count]=num;
			sum += num;
			count++;
			
		}while(num >0);
		
		if(count==0) {
			System.out.println("입력한 숫자가 없습니다.");
			
		}else {
			System.out.println("===계산식=====");
			for(int i=0;i<count;i++) {
				System.out.println(number[i]+"+");
			}
			
			System.out.println(number[count]-1);
			System.out.println("합계:" + sum + " / 평균:" + ((double)sum/count));
		}
		
	
		// 출력 형식을 String으로 출력
//		String total="";
//		
//		do {
//			System.out.println("숫자 입력(0또는 음수면 종료)>");
//			num = scan.nextInt();
//			if(num>0) {
//				sum += num;
//				count++;
//				total = total.concat("+")
//						.concat(String.valueOf(num));		// +1+2+3
//			}
//		}while(num>0);
//		
//		if(count==0) {
//			System.out.println("입력한 숫자가 없습니다.");
//			
//		}else {
//			System.out.println("===계산식=====");
//			System.out.println(total.substring(1));
//			System.out.println("합계:" + sum + " / 평균:" + ((double)sum/count));
//		}
		
		
/*
		Scanner scan = new Scanner(System.in);
		int cnt =0;
		double sum = 0;
		int [] arr = new int[1];
		
		while(true) {
			String str = scan.next();
			int num = Integer.parseInt(str);
			
			if(str.equals("0") || str.equals("-")) {
				// 계산
				for(int i=0;i<arr.length;i++) {
					if(i==0) {
						System.out.print( "입력 : " + arr[i]);
					}else {
					System.out.print( " + " + arr[i]);
					}
					sum += arr[i];
				}
				System.out.println();
				System.out.println("합계 : " + (int)sum);
				System.out.printf("평균 : %.2f", (double)sum/cnt);
				break;
			}
			
			int[] arr1 = new int[cnt+1];
			
			// 구 배열에서 새 배열로 값 증가
			System.arraycopy(arr, 0, arr1, 0, arr.length);
			arr=arr1;
			
			arr[cnt] = num;
			System.out.println(Arrays.toString(arr));
			cnt++;
		}
*/
	}


}
