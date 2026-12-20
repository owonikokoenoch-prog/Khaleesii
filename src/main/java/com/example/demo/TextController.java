package com.example.demo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class TextController{
private String fileName="";
//create a place to hold text, start empty
private String userText="";
//WHEN someone sends text to api/save:
@GetMapping("/api/load")
public String getText() throws IOException{
    return Files.readString(Path.of(fileName));
}

@PostMapping("/api/save")
public String setText(@RequestBody String newText) throws IOException{
    Files.writeString(Path.of(fileName), newText);
    return "done"; 
}
}
    


















