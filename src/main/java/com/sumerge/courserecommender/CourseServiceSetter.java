package com.sumerge.courserecommender;

import org.springframework.beans.factory.annotation.Qualifier;
import java.util.List;

public class CourseServiceSetter {
    CourseRecommender courseRecommender;

    @Qualifier("physicsCourseRecommender")
    public void setCourseRecommender(CourseRecommender courseRecommender) {
        this.courseRecommender = courseRecommender;
    }
    public List<Course> getRecommendedCourses()
    {
        return courseRecommender.recommendedCourses();
    }
}
