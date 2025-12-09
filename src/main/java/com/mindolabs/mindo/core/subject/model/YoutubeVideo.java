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
@Document(collection = Collections.YOUTUBE_VIDEOS)
public class YoutubeVideo extends BaseDocument<ObjectId> {
    private ObjectId userId;
    private ObjectId subjectId;
    private ObjectId topicId;
    private String title;
    private String descPreview;
    private String ytVideoId;
}
