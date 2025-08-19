package com.example.forum.service;

import com.example.forum.domain.Topic;
import com.example.forum.domain.TopicStatus;
import com.example.forum.domain.User;
import com.example.forum.dto.TopicDtos;
import com.example.forum.repository.TopicRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TopicService {

    private final TopicRepository topicRepository;

    public TopicService(TopicRepository topicRepository) {
        this.topicRepository = topicRepository;
    }

    @Transactional
    public Topic create(TopicDtos.TopicCreateRequest req, User author) {
        Topic t = new Topic();
        t.setTitle(req.title);
        t.setMessage(req.message);
        t.setAuthor(author);
        t.setStatus(TopicStatus.OPEN);
        return topicRepository.save(t);
    }

    public List<Topic> findAll() {
        return topicRepository.findAll();
    }

    public Topic findById(Long id) {
        return topicRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico não encontrado"));
    }

    @Transactional
    public Topic update(Long id, TopicDtos.TopicUpdateRequest req) {
        Topic t = findById(id);
        t.setTitle(req.title);
        t.setMessage(req.message);
        if (req.status != null) t.setStatus(req.status);
        return t;
    }

    @Transactional
    public void delete(Long id) {
        topicRepository.deleteById(id);
    }
}
