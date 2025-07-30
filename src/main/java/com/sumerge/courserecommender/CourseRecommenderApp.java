package com.sumerge.courserecommender;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CourseRecommenderApp {

	public static void main(String[] args) {
		SpringApplication.run(CourseRecommenderApp.class, args);
	}

	@Bean
	public CommandLineRunner run(CourseService courseService) {
		return args -> {
			for (Course course : courseService.getRecommendedCourses()) {
				System.out.println("Recommended: " + course.getTitle());
			}
		};
	}
}
