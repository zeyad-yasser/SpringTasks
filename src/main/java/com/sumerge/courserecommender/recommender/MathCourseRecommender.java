package com.sumerge.courserecommender.recommender;

import com.sumerge.courserecommender.model.Course;
import org.springframework.stereotype.Component;

import java.util.List;

@Component("mathCourseRecommender")
public class MathCourseRecommender implements CourseRecommender {
    @Override
    public List<Course> recommendedCourses() {
        return List.of(new Course("Calculus"), new Course("Discrete Mathematics"));
    }
}
