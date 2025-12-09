package com.mindolabs.mindo.core.subject.repository;

import com.mindolabs.mindo.core.subject.model.Subject;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubjectRepository extends MongoRepository<Subject, ObjectId> {

}
