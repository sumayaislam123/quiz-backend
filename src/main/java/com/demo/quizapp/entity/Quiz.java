package com.demo.quizapp.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Data
@Entity

public class Quiz {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String title;
    @ManyToMany(fetch = FetchType.EAGER)
    private List<Question> questions;
}
