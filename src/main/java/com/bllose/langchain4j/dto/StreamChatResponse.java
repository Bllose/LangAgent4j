package com.bllose.langchain4j.dto;

import java.time.LocalDateTime;

public class StreamChatResponse {
    private String type;
    private String content;
    private boolean done;
    private LocalDateTime timestamp;

    public StreamChatResponse() {
    }

    public StreamChatResponse(String type, String content, boolean done) {
        this.type = type;
        this.content = content;
        this.done = done;
        this.timestamp = LocalDateTime.now();
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
