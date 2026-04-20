package com.example.snippetmanager.service;

import com.example.snippetmanager.model.Snippet;
import com.example.snippetmanager.repository.SnippetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SnippetService {

    @Autowired
    private SnippetRepository snippetRepository;

    public List<Snippet> getAllSnippets() {
        return snippetRepository.findAll();
    }

    public List<Snippet> searchSnippets(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllSnippets();
        }
        return snippetRepository.findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword);
    }

    public Snippet saveSnippet(Snippet snippet) {
        if (snippet.getId() == null) {
            snippet.setCreatedAt(LocalDateTime.now());
        }
        return snippetRepository.save(snippet);
    }

    public Optional<Snippet> getSnippetById(Long id) {
        return snippetRepository.findById(id);
    }

    public void deleteSnippet(Long id) {
        snippetRepository.deleteById(id);
    }
}
