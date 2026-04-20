package com.example.snippetmanager.repository;

import com.example.snippetmanager.model.Snippet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SnippetRepository extends JpaRepository<Snippet, Long> {
    List<Snippet> findByTitleContainingIgnoreCaseOrCategoryContainingIgnoreCase(String title, String category);
}
