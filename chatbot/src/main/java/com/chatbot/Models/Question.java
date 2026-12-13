package com.chatbot.Models;

import java.beans.JavaBean;

@JavaBean
public class Question {
    private String questionText;
    private float[] vector;

    public  Question() {
    }

    public String getQuestionText() {
        return this.questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }
    public float[] getVector() {
        return this.vector;
    }

    public void setVector(float[] vector) {
        this.vector = vector;
    }
}
