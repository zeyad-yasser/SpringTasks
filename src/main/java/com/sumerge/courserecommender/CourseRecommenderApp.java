package com.sumerge.courserecommender;

import com.sumerge.courserecommender.model.Course;
import com.sumerge.courserecommender.service.CourseService;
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
            System.out.println("Recommended Courses:");
            for (Course course : courseService.getRecommendedCourses()) {
                System.out.println(" - " + course.getTitle());
            }
        };
    }
}

