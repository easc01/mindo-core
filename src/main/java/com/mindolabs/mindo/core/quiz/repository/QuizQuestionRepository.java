package com.mindolabs.mindo.core.quiz.repository;

import com.mindolabs.mindo.core.quiz.model.QuizQuestion;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizQuestionRepository extends MongoRepository<QuizQuestion, ObjectId> {
}
