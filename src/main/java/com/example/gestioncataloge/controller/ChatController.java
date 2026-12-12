package com.example.gestioncataloge.controller;

import com.example.gestioncataloge.tools.ProductTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ResponseEntity;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;



@CrossOrigin(origins = "http://localhost:4200")
@RestController

public class ChatController {
    private final ChatMemory chatMemory;
    private ChatClient chatClient;
    //pour l'injection d'un constructor en n'utilise pas allargsconstructor
    public ChatController(ChatClient.Builder chatClient, ChatMemory chatMemory, SyncMcpToolCallbackProvider  ProductTools)
    {

        this.chatMemory = chatMemory;
        this.chatClient=chatClient
                .defaultAdvisors(//lel memoire
                        a->a.advisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                                .param(ChatMemory.CONVERSATION_ID,"default"))
                .defaultTools(ProductTools)//pour manipuler la base//defaultTools hedha ya3ni maye5dem ke les méthodes eli fo9ha @Tools(bech maye5demch 7aja o5ra
                .defaultSystem("""
                        Tu es l’ assistant du service client de la boutique Polytechnique Sousse .
                        Tu disposes de deux familles d’outils distants :
                        1. Les outils PRODUITS ( searchProducts ,getProductsByCategory ...) : prix , stock et categorie des produits du catalogue .
                        2. L’outil DOCUMENTS ( searchKnowledgeBase ) : regles de la boutique ( retours , remboursements , livraison , garantie , moyens de
                        paiement ).
                        Regles :
                        - Si la question necessite plusieurs informations , appelle plusieurs outils avant de repondre .
                        - Pour une salutation ou une question de politesse , reponds directement sans outil .
                        - Si aucun outil ne fournit l’information , reponds : "Je ne sais pas "
                        .- Ne donne jamais d’ informations inventees .
                    """)
                .build();
    }
    @GetMapping("/agent")
    public String chat(@RequestParam String message) {

            return chatClient.prompt()
                    .user(message)
                    .call()
                    .content();


    }

}