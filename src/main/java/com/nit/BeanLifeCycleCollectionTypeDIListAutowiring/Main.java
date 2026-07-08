package com.nit.BeanLifeCycleCollectionTypeDIListAutowiring;

import java.util.Map;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) 
	{
		String str = "com/nit/BeanLifeCycleCollectionTypeDIListAutowiring/application-context.xml";
		ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext(str);
		LibraryService bean = context.getBean("libraryServivce", LibraryService.class);
		Map<String, Integer> nameAndCode = bean.getNameAndCode();
		System.out.println(nameAndCode);
		
		Library details = bean.getDetails(3);
		System.out.println(details);
		
		context.close();
	}

}
