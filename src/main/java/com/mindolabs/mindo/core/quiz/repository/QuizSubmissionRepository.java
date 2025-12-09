package com.mindolabs.mindo.core.quiz.repository;

import com.mindolabs.mindo.core.quiz.model.QuizSubmission;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizSubmissionRepository extends MongoRepository<QuizSubmission, ObjectId> {
}
