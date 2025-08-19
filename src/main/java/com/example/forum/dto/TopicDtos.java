package com.example.forum.dto;

import com.example.forum.domain.Topic;
import com.example.forum.domain.TopicStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.Instant;

public class TopicDtos {

    public static class TopicCreateRequest {
        @NotBlank @Size(min = 4, max = 120)
        public String title;
        @NotBlank @Size(min = 10, max = 5000)
        public String message;
    }

    public static class TopicUpdateRequest {
        @NotBlank @Size(min = 4, max = 120)
        public String title;
        @NotBlank @Size(min = 10, max = 5000)
        public String message;
        public TopicStatus status;
    }

    public static class TopicResponse {
        public Long id;
        public String title;
        public String message;
        public TopicStatus status;
        public Long authorId;
        public String authorName;
        public Instant createdAt;
        public Instant updatedAt;

        public static TopicResponse from(Topic t) {
            TopicResponse r = new TopicResponse();
            r.id = t.getId();
            r.title = t.getTitle();
            r.message = t.getMessage();
            r.status = t.getStatus();
            r.authorId = t.getAuthor().getId();
            r.authorName = t.getAuthor().getName();
            r.createdAt = t.getCreatedAt();
            r.updatedAt = t.getUpdatedAt();
            return r;
        }
    }
}
