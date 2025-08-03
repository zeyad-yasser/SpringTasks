package com.sumerge.courserecommender;
import java.util.List;

public class aiCourseRecommender implements CourseRecommender {
    public List<Course> recommendedCourses(){
        return List.of(new Course("AI Fundamentals"), new Course("Machine Learning"));
    }

}
