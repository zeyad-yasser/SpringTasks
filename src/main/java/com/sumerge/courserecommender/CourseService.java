package com.sumerge.courserecommender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {
     CourseRecommender courseRecommender;
     CourseRecommender  secCourseRecommender;
    // Here is the point of injection
    public CourseService(CourseRecommender courseRecommender, @Qualifier("physicsCourseRecommender") CourseRecommender secCourseRecommender) {
        this.courseRecommender = courseRecommender;
        this.secCourseRecommender =secCourseRecommender;
    }




    public List<Course> getRecommendedCourses() {
        if(courseRecommender!=null) return courseRecommender.recommendedCourses();
        else return secCourseRecommender.recommendedCourses();
    }
}
