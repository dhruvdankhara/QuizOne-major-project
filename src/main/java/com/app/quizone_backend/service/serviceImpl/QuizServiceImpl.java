package com.app.quizone_backend.service.serviceImpl;

import com.app.quizone_backend.dto.request.OptionsRequest;
import com.app.quizone_backend.dto.request.QuestionsRequest;
import com.app.quizone_backend.dto.request.QuizCreateRequest;
import com.app.quizone_backend.dto.response.QuizCreatedResponse;
import com.app.quizone_backend.entity.Option;
import com.app.quizone_backend.entity.Question;
import com.app.quizone_backend.entity.Quiz;
import com.app.quizone_backend.entity.Users;
import com.app.quizone_backend.exception.BadRequestException;
import com.app.quizone_backend.exception.NotFoundException;
import com.app.quizone_backend.repository.QuizRepository;
import com.app.quizone_backend.repository.UsersRepository;
import com.app.quizone_backend.security.JwtUtil;
import com.app.quizone_backend.security.RoleCheckUtil;
import com.app.quizone_backend.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class QuizServiceImpl implements QuizService {
    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private RoleCheckUtil roleCheckUtil;

    @Override
    @Transactional
    public QuizCreatedResponse createQuiz(QuizCreateRequest quizCreateRequest) {
        String userId = jwtUtil.getUserId();

        System.out.println("Extracting via jwtUtil.getUserId(): " + userId);

        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException(NotFoundException.NotFound.USER_NOT_FOUND));

        roleCheckUtil.checkRoleForQuizCreation(user);

        Quiz quiz = new Quiz();
        quiz.setQuizName(quizCreateRequest.getQuizName());
        quiz.setPublic(quizCreateRequest.isPublic());
        quiz.setMultipleChoice(quizCreateRequest.isMultipleChoice());
        quiz.setQuizDescription(quizCreateRequest.getQuizDescription());
        quiz.setSuffle(quizCreateRequest.isSuffle());
        quiz.setDifficultyLevel(quizCreateRequest.getDifficultyLevel());
        quiz.setCreatedAt(LocalDateTime.now());
        quiz.setUser(user);

        if (quizCreateRequest.getQuizName() == null || quizCreateRequest.getQuizName().trim().isEmpty()) {
            throw new BadRequestException(BadRequestException.BadRequest.NAME_IS_REQUIRED);
        }

        if (quizCreateRequest.getQuestions() == null || quizCreateRequest.getQuestions().isEmpty()) {
            throw new BadRequestException(BadRequestException.BadRequest.QUESTION_IS_REQUIRED);
        }

        List<Question> questions = new ArrayList<>();

        for (QuestionsRequest questionsRequest : quizCreateRequest.getQuestions()) {
            if (questionsRequest.getQuestion() == null || questionsRequest.getQuestion().trim().isEmpty()) {
                throw new BadRequestException(BadRequestException.BadRequest.QUESTION_TEXT_IS_REQUIRED);
            }

            if (questionsRequest.getOptions() == null || questionsRequest.getOptions().size() < 2) {
                throw new BadRequestException(BadRequestException.BadRequest.OPTION_IS_REQUIRED);
            }

            Question question = new Question();
            question.setQuestionText(questionsRequest.getQuestion());
            question.setCreatedAt(LocalDateTime.now());
            question.setQuiz(quiz);

            List<Option> options = new ArrayList<>();
            int correctOption = 0;

            for (OptionsRequest optionsRequest : questionsRequest.getOptions()) {
                if (optionsRequest.getOption() == null || optionsRequest.getOption().trim().isEmpty()) {
                    throw new BadRequestException(BadRequestException.BadRequest.OPTION_TEXT_IS_REQUIRED);
                }

                Option option = new Option();
                option.setOptionText(optionsRequest.getOption());
                option.setCorrect(optionsRequest.isCorrect());

                option.setQuestion(question);

                if (optionsRequest.isCorrect()) {
                    correctOption++;
                }

                options.add(option);
            }

            if (correctOption == 0) {
                throw new BadRequestException(BadRequestException.BadRequest.CORRECT_OPTION_IS_REQUIRED);
            }

            if (!quiz.isMultipleChoice() && correctOption > 1) {
                throw new BadRequestException(BadRequestException.BadRequest.MULTIPLE_CORRECT_OPTIONS_NOT_ALLOWED);
            }

            question.setOptions(options);
            questions.add(question);
        }
        quiz.setQuestions(questions);

        quizRepository.save(quiz);

        return QuizCreatedResponse.setQuizCreatedResponse(quiz, user);
    }
}
