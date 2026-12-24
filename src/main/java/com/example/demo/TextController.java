package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;
import java.util.HashMap;


@RestController
public class TextController{
private final Map<String, String> notes=new HashMap<>();

@PostMapping("/api/save/{code}")
public String save(@PathVariable String code, @RequestBody String text){
  notes.put(code, text);
  return "Saved";
}

@GetMapping("/api/load/{code}")
public String load(@PathVariable String code ){
  return notes.getOrDefault(code, "");
}
}
    


















