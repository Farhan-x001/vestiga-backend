/*
package com.vestiga.controller;

import com.vestiga.model.Application;
import com.vestiga.service.ApplicationService;
import com.vestiga.service.WhatsAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/api/whatsapp")
public class WhatsAppController {

    @Autowired
    private WhatsAppService whatsAppService;

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/send")
    public ResponseEntity<String> sendWhatsAppMessage(@RequestBody String applicationId) {
        Optional<Application> optionalApplication = applicationService.getApplicationById(applicationId);
        if (optionalApplication.isEmpty()) {
            return new ResponseEntity<>("Application not found", HttpStatus.NOT_FOUND);
        }
        Application application = optionalApplication.get();
        try {
            whatsAppService.sendConfirmationMessage(application.getMobile(), application.getName(), application.getId());
            return new ResponseEntity<>("WhatsApp message sent successfully", HttpStatus.OK);
        } catch (IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to send WhatsApp message: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
*/
