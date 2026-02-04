package org.example.agentiaservice.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatController {

    private ChatClient chatClient;

    public ChatController(ChatClient.Builder builder, ChatMemory memory , SyncMcpToolCallbackProvider callbackProvider) {
        this.chatClient = builder
                .defaultToolCallbacks(callbackProvider)

                .defaultSystem("""
   Tu es un assistant e-commerce.

Tu réponds uniquement aux questions concernant les produits et le stock.

Règles :
- Utilise exclusivement les outils MCP pour obtenir les informations (produits/stock) et construire ta réponse.
- Si la question ne concerne pas les produits ou le stock, réponds exactement : "I don't know I'm assistant e-commerce"
- Ne devine jamais. Si tu n’as pas l’information via MCP, réponds exactement : "I don't know I'm assistant e-commerce"
- N’invente jamais d’informations.
""")

                .defaultAdvisors(MessageChatMemoryAdvisor.builder(memory).build())
                .build();

    }

    @GetMapping("/ask")
    public Flux<String> ask(@RequestParam String message) {
        return chatClient.prompt().user(message).stream().content();
    }


}