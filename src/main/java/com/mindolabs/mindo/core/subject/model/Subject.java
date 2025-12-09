package com.mindolabs.mindo.core.subject.model;

import com.mindolabs.mindo.core.common.constant.Collections;
import com.mindolabs.mindo.core.common.model.BaseDocument;
import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = Collections.SUBJECTS)
public class Subject extends BaseDocument<ObjectId> {
    private ObjectId userId;
    private String name;
    private String thumbnailUri;
    private String views;
}
