package com.jdkt.backend.controller;

import org.springframework.web.bind.annotation.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    @PostMapping
    public String saveFeedback(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String batch,
            @RequestParam int rating) throws Exception {

        Connection conn = DriverManager.getConnection(
                "jdbc:mysql://mysql:3306/jdkt",
                "root",
                "root");

        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO feedback(name,email,batch,rating) VALUES (?,?,?,?)");

        ps.setString(1, name);
        ps.setString(2, email);
        ps.setString(3, batch);
        ps.setInt(4, rating);

        ps.executeUpdate();
        conn.close();

        return "Saved";
    }
}
