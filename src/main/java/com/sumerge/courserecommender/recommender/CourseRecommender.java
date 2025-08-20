package com.sumerge.courserecommender.recommender;

import com.sumerge.courserecommender.model.Course;
import java.util.List;

public interface CourseRecommender {
    List<Course> recommendedCourses();
}

