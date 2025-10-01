package com.rag.playground.ragplayground.service;
import org.springframework.stereotype.Service;

@Service
public class ContextEnricher {

    // Mock enrichment with event context
    public String enrichQuestion(String question) {
        String mockEventContext = "Recent Splunk events: error codes, user login attempts, system alerts";
        return question + "\n\nContext:\n" + mockEventContext + "\nGenerate a Splunk query.";
    }
}
