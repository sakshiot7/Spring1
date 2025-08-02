package com.sts;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test 
{
	public static void main(String[] args)
	{
		ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");	
		
		Teacher teacher = context.getBean(Teacher.class);
		System.out.println(teacher);
	}
}
