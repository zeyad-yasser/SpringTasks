package com.sumerge.courserecommender;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AiCourseRecommender implements CourseRecommender {
    public List<Course> recommendedCourses(){
        return List.of(new Course("AI Fundamentals"), new Course("Machine Learning"));
    }

}
