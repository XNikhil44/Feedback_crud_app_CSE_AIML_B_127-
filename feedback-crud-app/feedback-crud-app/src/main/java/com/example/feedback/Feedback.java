

package com.example.feedback;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "feedbacks")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private String email;
    private String message;
    private int rating; // 1 to 5

    @Column(name = "submitted_at")
    private LocalDateTime submittedAt;

    // Default constructor
    public Feedback() {
        this.submittedAt = LocalDateTime.now();
    }

    // Parameterized constructor
    public Feedback(String customerName, String email, String message, int rating) {
        this.customerName = customerName;
        this.email = email;
        this.message = message;
        this.rating = rating;
        this.submittedAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }

    // toString method (optional)
    @Override
    public String toString() {
        return "Feedback{" +
                "id=" + id +
                ", customerName='" + customerName + '\'' +
                ", email='" + email + '\'' +
                ", message='" + message + '\'' +
                ", rating=" + rating +
                ", submittedAt=" + submittedAt +
                '}';
    }
}