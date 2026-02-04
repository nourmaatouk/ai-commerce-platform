package org.example.agentiaservice.dto;

import java.util.Map;

public record AiResponse(String intent, String answer, Map<String,Object> data) {
}
