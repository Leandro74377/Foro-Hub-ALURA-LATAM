package com.forohub.service;

import com.forohub.dto.TopicDTO;
import com.forohub.entity.Topic;
import com.forohub.repository.TopicRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class TopicService {

    @Autowired
    private TopicRepository repository;

    private TopicDTO toDTO(Topic topic) {
        return new TopicDTO(topic.getId(), topic.getTitle(), topic.getDescription());
    }

    private Topic toEntity(TopicDTO dto) {
        Topic topic = new Topic();
        topic.setId(dto.getId());
        topic.setTitle(dto.getTitle());
        topic.setDescription(dto.getDescription());
        return topic;
    }

    public TopicDTO create(TopicDTO dto) {
        Topic saved = repository.save(toEntity(dto));
        return toDTO(saved);
    }

    public List<TopicDTO> findAll() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public Optional<TopicDTO> findById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    public Optional<TopicDTO> update(Long id, TopicDTO dto) {
        return repository.findById(id).map(existing -> {
            existing.setTitle(dto.getTitle());
            existing.setDescription(dto.getDescription());
            Topic updated = repository.save(existing);
            return toDTO(updated);
        });
    }

    public boolean delete(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
