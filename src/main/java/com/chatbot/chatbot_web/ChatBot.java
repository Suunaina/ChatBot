package com.chatbot.chatbot_web;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.*;

public class ChatBot {
    private String faqFilePath;

    public ChatBot(String faqFileName) {
        this.faqFilePath = faqFileName;
    }

    // Load FAQs from file
    private Map<String, String> loadFAQs() {
        Map<String, String> faqs = new HashMap<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(faqFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    faqs.put(parts[0].trim().toLowerCase(), parts[1].trim());
                }
            }
        } catch (Exception e) {
            System.err.println("Error loading FAQs: " + e.getMessage());
        }
        return faqs;
    }

    // Simple tokenizer: lowercase + split by space + remove punctuation
    private Set<String> tokenize(String sentence) {
        sentence = sentence.toLowerCase().replaceAll("[^a-z0-9 ]", "");
        String[] words = sentence.split("\\s+");
        return new HashSet<>(Arrays.asList(words));
    }

    public String getResponse(String message) {
        Map<String, String> faqs = loadFAQs();
        Set<String> inputWords = tokenize(message);

        String bestMatch = null;
        int maxOverlap = 0;

        for (String key : faqs.keySet()) {
            Set<String> faqWords = tokenize(key);
            Set<String> intersection = new HashSet<>(inputWords);
            intersection.retainAll(faqWords);
            int overlap = intersection.size();

            if (overlap > maxOverlap) {
                maxOverlap = overlap;
                bestMatch = key;
            }
        }

        // Threshold: must match at least 1 word
        if (maxOverlap >= 1) {
            return faqs.get(bestMatch);
        }

        return "Sorry, I don’t know how to answer that yet 🤔";
    }
}
