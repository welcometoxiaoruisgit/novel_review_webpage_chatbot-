package com.elec5619.course_pro_backend.service;

import com.elec5619.course_pro_backend.model.Course;

import java.util.List;

public interface AIChatService {
    String processUserMessage(String prompt);
    List<Course> getCourseRecommendations(String inputMessage, List<Course> relatedCourses);
}