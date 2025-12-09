package com.mindolabs.mindo.core.quiz.model;

import com.mindolabs.mindo.core.common.constant.Collections;
import com.mindolabs.mindo.core.common.model.BaseDocument;
import com.mindolabs.mindo.core.quiz.constant.Difficulty;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = Collections.QUIZZES)
public class Quiz extends BaseDocument<ObjectId> {
    private ObjectId userId;
    private String title;
    private Difficulty difficulty;
    private Integer questionCount;
}
