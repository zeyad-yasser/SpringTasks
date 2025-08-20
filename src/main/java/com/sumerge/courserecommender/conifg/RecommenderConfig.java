package com.sumerge.courserecommender.conifg;

import com.sumerge.courserecommender.recommender.CourseRecommender;
import com.sumerge.courserecommender.recommender.AiCourseRecommender;
import com.sumerge.courserecommender.recommender.MathCourseRecommender;
import com.sumerge.courserecommender.recommender.PhysicsCourseRecommender;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

public class RecommenderConfig {
    @Bean
    @Primary
    public CourseRecommender mathCourseRecommender() {
        return new MathCourseRecommender();
    }

    @Bean
    @Qualifier("physicsCourseRecommender")
    public CourseRecommender physicsCourseRecommender(){
        return  new PhysicsCourseRecommender();
    }
    @Bean
    @Qualifier("AiCourseRecommender")
    public CourseRecommender aiCourseRecommender() {
        return new AiCourseRecommender();
    }

}
