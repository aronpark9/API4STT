package com.example.payload_api;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class PayloadController {

    @PostMapping("/process")
    public PayloadResponse processPayload(@RequestBody PayloadRequest request) {
        PayloadResponse response = new PayloadResponse();
        List<PayloadResponse.Result> results = new ArrayList<>();

        // payloads 리스트를 분해하여 각 payloadId와 응답 시각 추가
        for (PayloadRequest.Payload payload : request.getPayloads()) {
            PayloadResponse.Result result = new PayloadResponse.Result();
            result.setPayloadId(payload.getPayloadId());
            result.setReceivedAt(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            results.add(result);
        }

        response.setResults(results);
        return response;
    }
}

