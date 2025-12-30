package com.example.feedback;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // Serve the index.html page
    @GetMapping("/")
    public String homePage() {
        return "index.html";
    }

    // Serve the view-feedbacks.html page
    @GetMapping("/view-feedbacks")
    public String viewFeedbacksPage() {
        return "view-feedbacks.html";
    }
}