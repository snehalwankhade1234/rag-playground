package com.rag.playground.ragplayground.model;
import lombok.Data;

@Data
public class QueryResponse {
    private String splunkQuery;
    private String enrichedPrompt;
}
