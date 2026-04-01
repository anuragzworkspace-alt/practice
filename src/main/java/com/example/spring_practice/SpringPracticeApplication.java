package com.example.spring_practice;

import java.util.*;
import java.util.stream.Stream;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
@ConfigurationProperties(prefix="app")
public class SpringPracticeApplication {
	public static  String name;
	public static void main(String[] args) {


		SpringApplication.run(SpringPracticeApplication.class, args);
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		User user = context.getBean(User.class);
		Map<String, Integer> map = new HashMap<>();

		System.out.println(user.getName());
		Comparator<Employee> cmp = (e1, e2) -> Integer.compare(e1.getId(), e2.getId());
		Set<Employee> set = new TreeSet<>(cmp);

		set.add(new Employee(1, "A"));
		set.add(new Employee(1, "B"));

		System.out.println(set.size());
		System.out.println(name);

		List<String> strArr = Arrays.asList("1,2,3", "3,4,5", "6,abc,7", "8,9,10", "10,2,4");



	}

}
