package com.sumerge.courserecommender;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import com.sumerge.beanManagement.ai_recommender_lib.*;
import com.sumerge.beanManagement.ai_recommender_lib.CourseRecommender;


@SpringBootApplication(scanBasePackages = {
		"com.sumerge.courserecommender",
		"com.sumerge.beanManagement.ai_recommender_lib"
})
public class CourseRecommenderApp {

	public static void main(String[] args) {
		/*SpringApplication.run(CourseRecommenderApp.class, args);

		AiCourseRecommender aiRecommender = context.getBean(AiCourseRecommender.class);

		System.out.println(aiRecommender.recommendedCourses());
		*/
		ApplicationContext context = SpringApplication.run(CourseRecommenderApp.class,args);
		AiCourseRecommender aiRecommender = context.getBean(AiCourseRecommender.class);
		for (Course course : aiRecommender.recommendedCourses()) {
			System.out.println("Recommended: " + course.getTitle());
		}

	}






	@Bean
	public CommandLineRunner run(CourseServiceConstructor courseServiceConstructor, CourseServiceSetter courseServiceSetter, CourseServiceByName courseServiceByName)
	{
		return args -> {
			System.out.println("Constructor Injection:");
			for (Course course : courseServiceConstructor.getRecommendedCourses()) {
				System.out.println("Recommended: " + course.getTitle());
			}
			System.out.println("\nSetter Injection with Qualifier:" );
			for (Course course : courseServiceSetter.getRecommendedCourses()) {
				System.out.println("Recommended: " + course.getTitle());
			}
			System.out.println("\nField Injection by name:");
			for (Course course : courseServiceByName.getRecommendedCourses()) {
				System.out.println("Recommended: " + course.getTitle());
			}
		};
	}
}
