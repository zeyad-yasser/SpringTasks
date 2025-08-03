package com.sumerge.courserecommender;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import com.sumerge.beanManagement.ai_recommender_lib.*;
import com.sumerge.beanManagement.ai_recommender_lib.CourseRecommender;


@SpringBootApplication
public class CourseRecommenderApp {

	public static void main(String[] args) {
		SpringApplication.run(CourseRecommenderApp.class, args);

		CourseRecommender recommender = new AiCourseRecomender();
		System.out.println(recommender.recommendedCourses());

	}

	@Bean
	public CommandLineRunner run(CourseServiceConstructor courseServiceConstructor, CourseServiceSetter courseServiceSetter, CourseServiceByName courseServiceByName) {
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
