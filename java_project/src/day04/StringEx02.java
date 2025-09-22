package day04;

public class StringEx02 {

	public static void main(String[] args) {
		/* fileNae.suffix 
		 * 파일명과 확장자를 분리하여 출력
		 * 확장자가 "java"면 자바파일 입니다. 아니면 기타파일입니다.
		 * 
		 * 
		 */
		
		String fileName = "자바의정서.jpg";
		
		int ip = fileName.indexOf(".");
		
		System.out.println(fileName.substring(0,ip));
		System.out.println(fileName.substring(ip+1));
		if(fileName.substring(ip+1).equals("java")) {
			System.out.println("자바 파일 입니다.");
		}else{
			System.out.println("기타 파일 입니다.");
		}
		
		String[] fileArr = fileName.split("\\.");
		for(String f : fileArr) {
			System.out.println(f);
		}
		

	}

}
