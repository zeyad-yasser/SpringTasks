package com.sumerge.courserecommender;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;
//@Service
public class CourseServiceSetter {
    CourseRecommender courseRecommender;

    //@Qualifier("physicsCourseRecommender")
    //@Autowired
    public void setCourseRecommender(@Qualifier("physicsCourseRecommender") CourseRecommender courseRecommender) {
        this.courseRecommender = courseRecommender;
    }
    public List<Course> getRecommendedCourses()
    {
        return courseRecommender.recommendedCourses();
    }
}
