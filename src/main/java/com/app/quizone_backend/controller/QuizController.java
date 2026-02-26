package com.app.quizone_backend.controller;

import com.app.quizone_backend.dto.request.QuizCreateRequest;
import com.app.quizone_backend.dto.response.ApiResponse;
import com.app.quizone_backend.dto.response.QuizCreatedResponse;
import com.app.quizone_backend.enums.message.SuccessMessageEnum;
import com.app.quizone_backend.service.QuizService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {
    @Autowired
    private QuizService quizService;

    @PostMapping("/create-quiz")
    public ResponseEntity<Object> createQuiz(@RequestBody QuizCreateRequest quizCreateRequest, HttpServletRequest request){
        QuizCreatedResponse quizCreatedResponse = quizService.createQuiz(quizCreateRequest);

        return ApiResponse.setResponse(SuccessMessageEnum.QUIZ_CREATED_SUCCSEFULLY.getValue(), quizCreatedResponse, HttpStatus.OK, request);
    }
}
