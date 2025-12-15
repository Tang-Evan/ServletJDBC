package com.phctw.bean;

import java.sql.Date;

public class Student {
	private String sno; //學號
	private String sname; //名字
	private Date sbday; //出生日期
	private int ssex; //性別（1，0）
	private String smail; // Email
	private String spwd; // Email密碼
	
	
	//構造方法
	public Student(String sno, String sname, Date sbday, int ssex, String smail, String spwd) {
		this.sno = sno;
		this.sname = sname;
		this.sbday = sbday;
		this.ssex = ssex;
		this.smail = smail;
		this.spwd = spwd;
	}
	
	@Override
	public String toString() {
		return "[sno=" + sno + ", sname=" + sname + ", sbday=" + sbday + ", ssex=" + ssex + ", smail=" + smail
				+ ", spwd=" + spwd + "]";
	}
	
	//Getter & Setter方法
	public String getSno() {
		return sno;
	}
	public void setSno(String sno) {
		this.sno = sno;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public Date getSbday() {
		return sbday;
	}
	public void setSbday(Date sbday) {
		this.sbday = sbday;
	}
	public int getSsex() {
		return ssex;
	}
	public void setSsex(int ssex) {
		this.ssex = ssex;
	}

	public String getSmail() {
		return smail;
	}
	public void setSmail(String smail) {
		this.smail = smail;
	}
	public String getSpwd() {
		return spwd;
	}
	public void setSpwd(String spwd) {
		this.spwd = spwd;
	}
	
}
