package com.mindolabs.mindo.core.auth.model;

import com.mindolabs.mindo.core.common.security.constant.Authority;
import com.mindolabs.mindo.core.common.constant.Collections;
import com.mindolabs.mindo.core.common.model.BaseDocument;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Getter
@Setter
@SuperBuilder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = Collections.ROLES)
public class Role extends BaseDocument<String> {
    private List<Authority> authorities;
}
