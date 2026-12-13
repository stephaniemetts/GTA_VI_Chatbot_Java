package com.chatbot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;

import org.postgresql.util.PGobject;

import com.chatbot.Models.*;

public class Dao {

    public boolean insertQuestion(Question question) {
        String insertQuery = "INSERT INTO questions (question_text, embedding) VALUES (?, ?)";
        // Implement the logic to insert the question into the database
        System.out.println("Connecting to PostgreSQL database...");

        // Try-with-resources statement ensures connection is auto-closed
        try (Connection connection = 
            DriverManager.getConnection("jdbc:postgresql://localhost:5432/GTA_VI_Chatbot", "postgres", "admin");
            PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {            
            if (connection != null) {
                System.out.println("Successfully connected to the database!");
            } 

        PGobject vectorObject = new PGobject();
        vectorObject.setType("vector");
        vectorObject.setValue(Arrays.toString(question.getVector()));

        preparedStatement.setString(1, question.getQuestionText());
        preparedStatement.setObject(2, vectorObject);

        if(preparedStatement.executeUpdate() > 0) {
            System.out.println("Question inserted successfully!");
        }
            
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
        return true;
        //TODO: Write the logic to also insert the vector calculated for the question
    }

    //TODO: Need to work on this
    // public int getCosineDistance() {
    //     String searchSql = "SELECT content, embedding <=> ?::vector AS distance FROM documents ORDER BY distance ASC LIMIT 5";
    //         try (PreparedStatement pstmt = conn.prepareStatement(searchSql)) {
    //             pstmt.setString(1, queryVector.toString());
    //             try (ResultSet rs = pstmt.executeQuery()) {
    //                 System.out.println("\nSearch Results:");
    //                 while (rs.next()) {
    //                     System.out.printf("- %s (Distance: %.4f)%n", rs.getString("content"), rs.getDouble("distance"));
    //                 }
    //             }
    //         }
    //         return 0;
    // }
}