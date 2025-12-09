package com.mindolabs.mindo.core.quiz.model;

import com.mindolabs.mindo.core.common.constant.Collections;
import com.mindolabs.mindo.core.common.model.BaseDocument;
import com.mindolabs.mindo.core.quiz.constant.Grade;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = Collections.QUIZ_SUBMISSIONS)
public class QuizSubmission extends BaseDocument<ObjectId> {
    private ObjectId userId;
    private ObjectId quizId;
    private Object submittedData;
    private Double percentage;
    private Grade grade;
}
