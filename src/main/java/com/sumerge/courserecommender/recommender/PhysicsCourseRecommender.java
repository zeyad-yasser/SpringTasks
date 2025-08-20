package com.sumerge.courserecommender.recommender;

import com.sumerge.courserecommender.model.Course;
import org.springframework.stereotype.Component;
import java.util.List;

@Component("physicsCourseRecommender")
public class PhysicsCourseRecommender implements CourseRecommender {
    @Override
    public List<Course> recommendedCourses() {
        return List.of(new Course("Physics 101"), new Course("Quantum Mechanics"));
    }
}

