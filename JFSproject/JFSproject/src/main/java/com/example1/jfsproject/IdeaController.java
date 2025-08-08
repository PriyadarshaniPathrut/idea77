package com.example1.jfsproject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ideas")
@CrossOrigin(origins = "*")
public class IdeaController {

    @Autowired
    private IdeaRepository ideaRepository;

    @GetMapping
    public List<Idea> getAllIdeas() {
        return ideaRepository.findAll();
    }

    @PostMapping
    public Idea createIdea(@RequestBody Idea idea) {
        return ideaRepository.save(idea);
    }

    @GetMapping("/{id}")
    public Idea getIdeaById(@PathVariable Long id) {
        return ideaRepository.findById(id).orElse(null);
    }

    @PutMapping("/{id}")
    public Idea updateIdea(@PathVariable Long id, @RequestBody Idea updatedIdea) {
        return ideaRepository.findById(id).map(idea -> {
            idea.setTitle(updatedIdea.getTitle());
            idea.setDescription(updatedIdea.getDescription());
            idea.setCategory(updatedIdea.getCategory());
            return ideaRepository.save(idea);
        }).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deleteIdea(@PathVariable Long id) {
        ideaRepository.deleteById(id);
    }
}
