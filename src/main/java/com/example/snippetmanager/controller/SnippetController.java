package com.example.snippetmanager.controller;

import com.example.snippetmanager.model.Snippet;
import com.example.snippetmanager.service.SnippetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class SnippetController {

    @Autowired
    private SnippetService snippetService;

    @GetMapping("/")
    public String viewHomePage(Model model, @RequestParam(name = "keyword", required = false) String keyword) {
        List<Snippet> listSnippets = snippetService.searchSnippets(keyword);
        model.addAttribute("snippets", listSnippets);
        model.addAttribute("keyword", keyword);
        return "index";
    }

    @GetMapping("/add")
    public String showAddSnippetForm(Model model) {
        Snippet snippet = new Snippet();
        model.addAttribute("snippet", snippet);
        return "add-snippet";
    }

    @PostMapping("/save")
    public String saveSnippet(@ModelAttribute("snippet") Snippet snippet) {
        snippetService.saveSnippet(snippet);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String showEditSnippetForm(@PathVariable(value = "id") Long id, Model model) {
        Optional<Snippet> snippetOptional = snippetService.getSnippetById(id);
        if (snippetOptional.isPresent()) {
            model.addAttribute("snippet", snippetOptional.get());
            return "edit-snippet";
        }
        return "redirect:/";
    }

    @PostMapping("/edit/{id}")
    public String updateSnippet(@PathVariable(value = "id") Long id, @ModelAttribute("snippet") Snippet snippet) {
        Optional<Snippet> existingSnippetOpt = snippetService.getSnippetById(id);
        if (existingSnippetOpt.isPresent()) {
            Snippet existingSnippet = existingSnippetOpt.get();
            existingSnippet.setTitle(snippet.getTitle());
            existingSnippet.setLanguage(snippet.getLanguage());
            existingSnippet.setCode(snippet.getCode());
            existingSnippet.setCategory(snippet.getCategory());
            snippetService.saveSnippet(existingSnippet);
        }
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteSnippet(@PathVariable(value = "id") Long id) {
        snippetService.deleteSnippet(id);
        return "redirect:/";
    }
}
