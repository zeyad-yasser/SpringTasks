package com.sumerge.courserecommender.recommender;
import com.sumerge.courserecommender.model.Course;
import org.springframework.stereotype.Component;

import java.util.List;



@Component("aiCourseRecommender")
public class AiCourseRecommender implements CourseRecommender {
    @Override
    public List<Course> recommendedCourses() {
        return List.of(new Course("AI Fundamentals"), new Course("Machine Learning"));
    }
}
