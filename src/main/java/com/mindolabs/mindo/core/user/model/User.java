package com.mindolabs.mindo.core.user.model;

import com.mindolabs.mindo.core.common.constant.Collections;
import com.mindolabs.mindo.core.common.model.BaseDocument;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = Collections.USERS)
public class User extends BaseDocument<ObjectId> {
    private String email;
    private String pwdHash;
    private String name;
    private List<String> roles;
}
