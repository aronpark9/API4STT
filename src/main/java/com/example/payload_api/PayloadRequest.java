package com.example.payload_api;

import lombok.Data;
import java.util.List;

@Data
public class PayloadRequest {
    private List<Payload> payloads;

    // getters and setters

    @Data
    public static class Payload {
        private String payloadId;
        private String apacket;
        private LangFlag langFlag;

        @Data
        public static class LangFlag {
            private String lang;
        }
    }
}

