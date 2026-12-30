package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class TextController {
private final NoteRepository repo;
public TextController(NoteRepository repo){this.repo=repo;}

@PostMapping("/api/save/{code}")
public String save(@PathVariable String code, @RequestBody String text){
  repo.save(new Note(code, text));
  return "Saved";
}

@GetMapping("/api/load/{code}")
public String load(@PathVariable String code ){
  return repo.findById(code).map(Note::getText).orElse("");
}
}
    


















