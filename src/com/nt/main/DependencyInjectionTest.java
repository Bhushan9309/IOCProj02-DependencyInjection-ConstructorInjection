package com.nt.main;

import org.springframework.context.support.FileSystemXmlApplicationContext;

import com.nt.beans.WishMessageGenerator;

public class DependencyInjectionTest 
{

	public static void main(String[] args) 
	{
		//create IOC Container
		FileSystemXmlApplicationContext ctx = new FileSystemXmlApplicationContext("src/com/nt/cfgs/applicationContext.xml");
		//get Spring beans class obj ref
		Object obj = ctx.getBean("wmg");
		//type casting
		WishMessageGenerator generator = (WishMessageGenerator) obj;
		//invoke business method
		
		String result = generator.showMessage("Bhushan");
		System.out.println("Result: "+ result);
		
		//close IOC Container
		ctx.close();

	}

}
