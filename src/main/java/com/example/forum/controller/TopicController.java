package com.example.forum.controller;

import com.example.forum.domain.Topic;
import com.example.forum.domain.User;
import com.example.forum.dto.TopicDtos;
import com.example.forum.service.TopicService;
import com.example.forum.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/topics")
public class TopicController {

    private final TopicService topicService;
    private final UserService userService;

    public TopicController(TopicService topicService, UserService userService) {
        this.topicService = topicService;
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<TopicDtos.TopicResponse> create(@Valid @RequestBody TopicDtos.TopicCreateRequest req,
                                                          @AuthenticationPrincipal UserDetails principal) {
        User author = userService.findByEmail(principal.getUsername());
        Topic t = topicService.create(req, author);
        return ResponseEntity.created(URI.create("/api/topics/" + t.getId()))
                .body(TopicDtos.TopicResponse.from(t));
    }

    @GetMapping
    public List<TopicDtos.TopicResponse> list() {
        return topicService.findAll().stream().map(TopicDtos.TopicResponse::from).toList();
    }

    @GetMapping("/{id}")
    public TopicDtos.TopicResponse get(@PathVariable Long id) {
        return TopicDtos.TopicResponse.from(topicService.findById(id));
    }

    @PutMapping("/{id}")
    public TopicDtos.TopicResponse update(@PathVariable Long id, @Valid @RequestBody TopicDtos.TopicUpdateRequest req) {
        return TopicDtos.TopicResponse.from(topicService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        topicService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
