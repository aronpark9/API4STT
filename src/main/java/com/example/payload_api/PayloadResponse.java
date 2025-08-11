package com.example.payload_api;

import lombok.Data;
import java.util.List;

@Data
public class PayloadResponse {
    private List<Result> results;

    // getters and setters

    @Data
    public static class Result {
        private String payloadId;
        private String receivedAt;
    }
}

