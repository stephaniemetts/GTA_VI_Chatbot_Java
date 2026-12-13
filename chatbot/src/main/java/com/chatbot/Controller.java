package com.chatbot;

import org.springframework.web.bind.annotation.*;
import com.chatbot.Models.*;

@RestController
@RequestMapping("/chatbot")
@CrossOrigin(origins = "*")

public class Controller {
    @GetMapping("/test") 
    public String test() {
        System.out.println("test called");
        return "test answer";
    }

    
    @PostMapping("/getQuestionResponse") 
    public String getQuestionResponse(@RequestBody Question question) {
        System.out.println("getQuestionResponse called with question: " + question.getQuestionText());
        Interface myObj = new Interface();
        Answer answer = myObj.getAnswerFromQuestion(question);
        return answer.toString();
    }

    @PostMapping("/uploadDocument")
    public String uploadDocuments() {
        System.out.println("uploadDocuments called");
        //todo implement document upload logic
        return "Document uploaded successfully";
    }

    //@PostMapping("/getQuestionResponse") 
    // public String getQuestionResponse(@RequestBody String) {
    //     System.out.println("getQuestionResponse called");
    //     return "test answer";
    // }

}
