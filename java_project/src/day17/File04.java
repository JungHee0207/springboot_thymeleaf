package day17;

import java.io.FileWriter;
import java.io.IOException;

public class File04 {

	public static void main(String[] args) throws IOException {
		// C:\web_0826_ljh\memo
		// 경로를 적지 않으면 내 프로젝트에 생성
		
		String fileName = "C:\\web_0826_ljh\\memo\\writer.txt";
		// 파일이름(경로 + 파일명 + 확장자)
		FileWriter fw = new FileWriter(fileName);
		
		for(int i=1;i<=10;i++) {
			String data = i+ ".test \n";
			fw.write(data);
		}
		fw.close();
	}

}
