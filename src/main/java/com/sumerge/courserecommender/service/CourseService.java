package com.sumerge.courserecommender.service;

import com.sumerge.courserecommender.model.Course;
import com.sumerge.courserecommender.recommender.CourseRecommender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRecommender courseRecommender;

    public CourseService(@Qualifier("mathCourseRecommender") CourseRecommender courseRecommender) {
        this.courseRecommender = courseRecommender;
    }

    public List<Course> getRecommendedCourses() {
        return courseRecommender.recommendedCourses();
    }
}

