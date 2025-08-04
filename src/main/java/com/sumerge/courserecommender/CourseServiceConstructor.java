package com.sumerge.courserecommender;

import org.springframework.stereotype.Service;
import java.util.List;

//@Service
public class CourseServiceConstructor {
     CourseRecommender courseRecommender;
    // Here is the point of injection
    public CourseServiceConstructor(CourseRecommender courseRecommender)  {
        this.courseRecommender = courseRecommender;
    }

    public List<Course> getRecommendedCourses() {
       return courseRecommender.recommendedCourses();
    }
}
