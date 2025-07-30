package com.sumerge.courserecommender;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Primary
public class mathCourseRecommender implements CourseRecommender{
    public List<Course> recommendedCourses() {
        return List.of(new Course("Calculus"), new Course("Discrete Mathematics"));
    }
}
