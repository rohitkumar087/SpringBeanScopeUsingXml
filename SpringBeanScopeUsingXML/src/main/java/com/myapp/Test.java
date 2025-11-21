package com.myapp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		ApplicationContext ac = new ClassPathXmlApplicationContext("Config.xml");
		
		Object obj = ac.getBean("t1");
		Object obj2 = ac.getBean("t1");

		System.out.println(obj.hashCode());
		System.out.println(obj2.hashCode());

		// So when we define our bean scope as singleton so it will create only one object.
		// for the confirmation we can compare the hashCode of both different object , both hashCode will be same 
		
		// But when we define our bean scope as prototype so it will create multiple object mean every time different object
		// By for the confirmation we can compare the hashCode of both different object , both hashCode will be different   
				
	}

}