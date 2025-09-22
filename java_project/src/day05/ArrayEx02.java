package day05;

public class ArrayEx02 {

	public static void main(String[] args) {
		// 그림파일만 출력 확장자가 jpg, png
		
		 String[] fileName = {
				 "이것이자바다.java","java의 정석.java","Array.txt",
				 "array.java","String.png","StringMethod.jpg",
				 "ArrayMethod.java","method.png","javaMethod.jpg"
		 };
		 
		 //System.out.println(fileName[0].substring(fileName[0].lastIndexOf(".")+1,fileName[0].length()));
		 boolean cnt = false;
		 
		 for(int i=0;i<fileName.length;i++) {
			 String str = fileName[i].substring(fileName[i].lastIndexOf(".")+1,fileName[i].length()).toLowerCase();
			 
			 //System.out.println(str);
			 
			 switch (str){
			 case "jpg" :
			 case "png" : 
				 System.out.println(fileName[i]); 
				 cnt=true; 
				 break;
			 }
			 
			 /*
			 if(str.equals("jpg")){
				 System.out.println(fileName[i]);
			 }
			 
			 if("png".equals(fileName[i].substring(fileName[i].lastIndexOf(".")+1,fileName[i].length()))){
				 System.out.println(fileName[i]);
			 }
			 */
		 }
		 if(cnt=true) {
			 System.out.println("그림 파일이 없습니다.");
		 }
	}

}
