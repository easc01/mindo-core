package com.mindolabs.mindo.core.quiz.dto;

import com.mindolabs.mindo.core.quiz.constant.OptionLabel;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuizOption {
    private OptionLabel label;
    private String option;
}
