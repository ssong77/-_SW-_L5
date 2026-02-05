package AuthorPkg;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;

public class AuthorInfo {
	private String name;
	private String bibun;
	private String date;
	private Date time;
	
	//생성자: 초기값 설정
	public AuthorInfo() {
		Calendar cal = new GregorianCalendar();
		this.time = cal.getTime();
		
		this.name = "송진우";
		this.bibun = "1234";
		this.date = "2026-02-04";
		
	}
	//Getter 메서드
	public Date getTime(){
		return time;
	}
	public String getName(){
		return name;
	}
	public String getBibun() {
		return bibun;
	}
	public String getDate(){
		return date;
	}
}
