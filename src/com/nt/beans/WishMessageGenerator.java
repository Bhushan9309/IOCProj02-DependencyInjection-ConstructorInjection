package com.nt.beans;

import java.time.LocalDate;
import java.time.LocalTime;

public class WishMessageGenerator 
{
	private LocalTime time;//HAS-A property
	private LocalDate date;//HAS-A property
	//private String favColor;// simple value
	private float age;// simple value
	
	public WishMessageGenerator(LocalTime time,LocalDate date,float age)
	{
		System.out.println("WishMessageGenerator::3-param constructor");
		this.time=time;
		this.date=date;
		this.age=age;
		
	}
	
	//setter methods for setter Injection cfgs(alt+shift+s,r)
	/*
	public void setTime(LocalTime time) {
		System.out.println("WishMessageGenerator.setTime()");
		this.time = time;
	}
   
	public void setDate(LocalDate date) {
		System.out.println("WishMessageGenerator.setDate()");
		this.date = date;
	}
	*//*
	public void setFavColor(String favColor) {
		System.out.println("WishMessageGenerator.setFavColor()");
		this.favColor = favColor;
	}
	*/
	
	//business method
	
	/*public void setAge(float age) {
		System.out.println("WishMessageGenerator.setAge()");
		this.age = age;
	}*/


	
	public String showMessage(String name)
	{
		System.out.println("WishMessageGenerator.showMessage()::"+time +"---"+date+"---"+age);
		//get current hour of the day
		
		int hour = time.getHour();
		if(hour<12)
		{
			return "Good Morning: "+name;
		}
		else if(hour<16)
		{
			return "Good Afternoon: "+name;
		}
		else if(hour<20)
		{
			return "Good Evening: "+name;
		}
		else 
		{
			return "Good Night: "+name;
		}
	}

}
