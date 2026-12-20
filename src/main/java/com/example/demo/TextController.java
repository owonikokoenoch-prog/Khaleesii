package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*") //Allow requests from our React frontend
public class TextController{

//create a place to hold text, start empty
private String userText="";
//WHEN someone sends text to api/save:
@GetMapping("/api/load")
public String getText(){
    return userText;
}

@PostMapping("/api/save")
public String setText(@RequestBody String newText){
    userText = newText;
    return "done"; 
}



<<<<<<< HEAD
=======
    
>>>>>>> 0f9f749cf58b806a5e4de4305b0d80c8e921ec87
}


















