package com.example.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*") //Allow requests from our React frontend
public class TextController{

    //This variable holds our synced text in memory
    private String syncedText = "Hello from server!";

    //1.When the frintend asks for the text (GET request)
    @GetMapping("/text")
    public String getText(){
        return syncedText;
    }

    //2.When the frontend sends new text (POST request)
    @PostMapping("/text")
    public String setText(@RequestBody String newText){
       this.syncedText = newText;
        return syncedText;
    }

    //This is just to tell Render the app is live!
    @GetMapping("/")
    public String home(){
        return "Khaleesii is running successfully!";
    }
}


















