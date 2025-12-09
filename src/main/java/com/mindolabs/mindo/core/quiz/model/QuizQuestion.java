package com.mindolabs.mindo.core.quiz.model;

import com.mindolabs.mindo.core.common.constant.Collections;
import com.mindolabs.mindo.core.common.model.BaseDocument;
import com.mindolabs.mindo.core.quiz.constant.OptionLabel;
import com.mindolabs.mindo.core.quiz.dto.QuizOption;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = Collections.QUIZ_QUESTIONS)
public class QuizQuestion extends BaseDocument<ObjectId> {
    private ObjectId userId;
    private ObjectId quizId;
    private String question;
    private QuizOption[] options;
    private OptionLabel correctOption;
}
