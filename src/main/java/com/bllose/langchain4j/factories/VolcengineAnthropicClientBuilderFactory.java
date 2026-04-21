package com.bllose.langchain4j.factories;

import dev.langchain4j.model.anthropic.internal.client.AnthropicClientBuilderFactory;
import dev.langchain4j.model.anthropic.internal.client.AnthropicClient;
import com.bllose.langchain4j.clients.VolcengineAnthropicClient;

public class VolcengineAnthropicClientBuilderFactory implements AnthropicClientBuilderFactory {
    
    @Override
    public AnthropicClient.Builder get() {
        return VolcengineAnthropicClient.builder();
    }
}