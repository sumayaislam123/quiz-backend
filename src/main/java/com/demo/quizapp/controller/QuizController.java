package com.demo.quizapp.controller;

import com.demo.quizapp.entity.QuestionWapper;
import com.demo.quizapp.entity.Response;
import com.demo.quizapp.entity.QuizResult;
import com.demo.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    private QuizService quizService;

    // Create Quiz
    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(
            @RequestParam String category,
            @RequestParam int numQ,
            @RequestParam String title) {
        return quizService.creatQuiz(category, numQ, title);
    }

    // Get Quiz Questions
    @GetMapping("/{id}")
    public ResponseEntity<List<QuestionWapper>> getQuizQuestions(@PathVariable Integer id) {
        return quizService.getQuizQuestions(id);
    }

    // Submit Quiz and Calculate Result
    @PostMapping("/submit/{id}")
    public ResponseEntity<QuizResult> submitQuiz(
            @PathVariable Integer id,
            @RequestBody List<Response> responses) {
        return quizService.calculateQuiz(id, responses);
    }
}

