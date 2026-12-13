package com.chatbot;
import com.chatbot.Models.*;
//import com.chatbot.Dao;
import com.chatbot.OllamaHelper;

public class Implementation {

    // Implement the logic to get the answer from the question
    public Answer getAnswerFromQuestion(Question question) {

        Dao dao = new Dao();
        OllamaHelper ollamaHelper = new OllamaHelper();

        //calling Ollama to get vectors for question
        question.setVector(ollamaHelper.getVectorForQuestion(question.getQuestionText()));

        //calling the Dao to insert question into database
        dao.insertQuestion(question);

        //call function to find answer to question based on vector match

        //return answers as answer object
        //return dao.getCosineDistance();
        return new Answer(); // Replace with actual answer retrieval logic
    }
}
