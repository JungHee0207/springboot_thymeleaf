package day04;

public class StringEx01 {

	public static void main(String[] args) {
		// 주민등록 번호를 참고하여 생년월일과 성별을 출력 / 나이
		String regNum = "990101-1234567";		// 1900년대생	=> 1(남) 2(여)
		String regNum1= "000101-3456789";		// 2000년대생 => 3(남) 4(여)
		
		int today = 2025;
		String bDay = regNum.substring(0,6);
		char ch = regNum.charAt(7);
		String sex;
		int age;
		 System.out.println(ch);
		
//		if(ch == '1' || ch == '3') {
//			sex = "남자";
//		}else {
//			sex = "여자";
//		}
		
		sex =(ch=='1'||ch=='3') ? "남" : "여";
		
		if(ch=='1' || ch =='2') {
			bDay = "19" + bDay;
		}else {
			bDay = "20" + bDay;
		}
		
		
//		switch (ch) {
//		case '1': case '3':
//			
//		}
		age = today - Integer.parseInt(bDay.substring(0,4)) + 1;
		//System.out.println("생년월일 : " + bDay);
		System.out.println("생년월일 : " + bDay.substring(0,4) + "년 " + bDay.substring(4,6) + "월 " + bDay.substring(6,8) + "일 " );
		System.out.println("성   별 : " + sex);
		System.out.println("나   이 : " + age + "세");
		
	}

}
