package com.sumerge.courserecommender;

import org.springframework.stereotype.Component;
import java.util.List;

@Component
    public class physicsCourseRecommender implements CourseRecommender{
        public List<Course> recommendedCourses() {
            return List.of(new Course("Physics101"),new Course("Physics102"),new Course("Physics103"));
        }
}
