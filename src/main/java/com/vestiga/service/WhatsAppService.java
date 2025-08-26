/*
package com.vestiga.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class WhatsAppService {

    @Value("${whatsapp.token}")
    private String whatsappToken;

    @Value("${whatsapp.phone_number_id}")
    private String whatsappPhoneNumberId;

    @Value("${whatsapp.api_url}")
    private String whatsappApiUrl;

    private final OkHttpClient httpClient = new OkHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void sendConfirmationMessage(String to, String name, String applicationId) throws IOException {
        String url = String.format("%s/%s/messages", whatsappApiUrl, whatsappPhoneNumberId);

        Map<String, Object> body = new HashMap<>();
        body.put("messaging_product", "whatsapp");
        body.put("to", to);
        body.put("type", "template");

        Map<String, Object> template = new HashMap<>();
        template.put("name", "application_confirmation"); // This template needs to be created in WhatsApp Business API
        
        Map<String, String> nameComponent = new HashMap<>();
        nameComponent.put("type", "body");
        nameComponent.put("text", name);
        
        Map<String, String> appIdComponent = new HashMap<>();
        appIdComponent.put("type", "body");
        appIdComponent.put("text", applicationId);

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("type", "body");
        parameters.put("parameters", new Map[]{nameComponent, appIdComponent});

        template.put("components", List.of(parameters));
        body.put("template", template);

        RequestBody requestBody = RequestBody.create(objectMapper.writeValueAsString(body), MediaType.get("application/json; charset=utf-8"));

        Request request = new Request.Builder()
                .url(url)
                .addHeader("Authorization", "Bearer " + whatsappToken)
                .post(requestBody)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                System.err.println("Failed to send WhatsApp message: " + response.body().string());
            } else {
                System.out.println("WhatsApp message sent successfully.");
            }
        }
    }
}
*/
