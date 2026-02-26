package com.app.quizone_backend.service;

import com.app.quizone_backend.dto.request.QuizCreateRequest;
import com.app.quizone_backend.dto.response.QuizCreatedResponse;

public interface QuizService {
    QuizCreatedResponse createQuiz(QuizCreateRequest quizCreateRequest);
}
