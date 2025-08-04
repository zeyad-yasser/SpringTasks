package com.sumerge.courserecommender;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;

public class RecommenderConfig {
    @Bean
    @Primary
    public CourseRecommender mathCourseRecommender() {
        return new mathCourseRecommender();
    }

    @Bean
    @Qualifier("physicsCourseRecommender")
    public CourseRecommender physicsCourseRecommender(){
        return  new physicsCourseRecommender();
    }
    //@Bean
    @Qualifier("AiCourseRecommender")
    public CourseRecommender aiCourseRecommender() {
        return new AiCourseRecommender();
    }

}
