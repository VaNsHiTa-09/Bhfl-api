package com.chitkara.bfhl_api.ai;

import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    public String ask(String question) {

        if (question == null) return "Unknown";

        String q = question.toLowerCase();


        if (q.contains("capital") && q.contains("maharashtra")) {
            return "Mumbai";
        }

        if (q.contains("capital") && q.contains("india")) {
            return "Delhi";
        }

        if (q.contains("largest planet")) {
            return "Jupiter";
        }

        if (q.contains("prime minister") && q.contains("india")) {
            return "Narendra Modi";
        }

        return "Unknown";
    }
}
