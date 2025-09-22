package day13;

import java.util.Calendar;
import java.util.Date;

public class Date01 {

	public static void main(String[] args) {
		// 날짜 시간 클래스
		/*
		 * Date 클래스 => Deprecated(비권장) 
		 * / Calendar / LocalDateTime
		 * 
		 */
		
		Date date = new Date();
		System.out.println(date);
		
		Calendar c = Calendar.getInstance();
		System.out.println(c.get(Calendar.YEAR));
		int year = c.get(Calendar.YEAR);
		// 월 0~11로 표현 +1
		System.out.println(c.get(Calendar.MONTH+1));
		int month = c.get(Calendar.MONTH)+1;
		System.out.println(c.get(Calendar.DAY_OF_MONTH));
		// 일(1)~토(7)
		System.out.println(c.get(Calendar.DAY_OF_WEEK));
		System.out.println(c.get(Calendar.DAY_OF_YEAR));
		int day = c.get(Calendar.DATE);
		
		int week = c.get(Calendar.DAY_OF_WEEK);
		String sWeek = null;
		
		switch(week) {
		case 1: sWeek = "일"; break;
		case 2: sWeek = "월"; break;
		case 3: sWeek = "화"; break;
		case 4: sWeek = "수"; break;
		case 5: sWeek = "목"; break;
		case 6: sWeek = "금"; break;
		case 7: sWeek = "토"; break;
		}
		
		// 2025-09-11(목)
		System.out.println(year+ "-"+ month + "-" + day + "("+ sWeek +")");
		int hour = c.get(Calendar.HOUR);
		int minute = c.get(Calendar.MINUTE);
		int second = c.get(Calendar.SECOND);
		
		// ampm => 0(am) 1(pm)
		System.out.println(c.get(Calendar.AM_PM));
		
		// 오후
		String str ="";
		int ampm = c.get(Calendar.AM_PM);
		
		if(ampm==0) {
			str = "오전";
		
		}else {
			str = "오후";
		}
		System.out.println(str + " " + hour +":"+minute+":"+second);
		System.out.println((ampm==1?"오후":"오전") + " " + hour +":"+minute+":"+second);
	}

}
