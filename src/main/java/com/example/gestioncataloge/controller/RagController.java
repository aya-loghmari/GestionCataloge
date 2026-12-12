package com.example.gestioncataloge.controller;

import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
//import org.springframework.ai.vectorstore.SearchRequest;
//import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {

    private ChatClient chatClient ;

//    public RagController(ChatClient.Builder chatClient, VectorStore vectorstore)
//    {
//        this.chatClient = chatClient
//                .defaultSystem("""
//                        Tu es l’assistant du service client de la boutique Polytechnique Sousse.
//                        Tu reponds UNIQUEMENT en te basant sur le contexte fourni.
//                        Si l’information n’est pas dans le contexte ,
//                        reponds : "Je ne dispose pas de cette information dans nos documents ."
//                        """)
//                .defaultAdvisors(
//                        QuestionAnswerAdvisor.builder(vectorstore)
//                                .searchRequest(SearchRequest.builder()
//                                        .similarityThreshold(0.5)
//                                        .topK(5)
//                                        .build())
//                                .build()
//                )
//                .build();
//    }

    @GetMapping("/naive-rag")
    public String naiveRag(@RequestParam String question)
    {
        return chatClient.prompt().user(question).call().content();
    }

}
