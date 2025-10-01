package com.rag.playground.ragplayground.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.rag.playground.ragplayground.model.QueryRequest;
import com.rag.playground.ragplayground.model.QueryResponse;
import com.rag.playground.ragplayground.service.ContextEnricher;
import com.rag.playground.ragplayground.service.OpenAiClient;

@RestController
@RequestMapping("/api/query")
public class QueryController {

    @Autowired
    private ContextEnricher enricher;

    @Autowired
    private OpenAiClient openAiClient;

    @PostMapping
    public QueryResponse createSplunkQuery(@RequestBody QueryRequest request) {
        String enrichedPrompt = enricher.enrichQuestion(request.getQuestion());
        String splunkQuery = openAiClient.generateSplunkQuery(enrichedPrompt);

        QueryResponse response = new QueryResponse();
        response.setSplunkQuery(splunkQuery);
        response.setEnrichedPrompt(enrichedPrompt);
        return response;
    }
}
