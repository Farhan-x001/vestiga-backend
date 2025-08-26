/*
package com.vestiga.controller;

import com.vestiga.model.Application;
import com.vestiga.service.ApplicationService;
import com.vestiga.service.GoogleSheetsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Optional;

@RestController
@RequestMapping("/api/sheets")
public class SheetsController {

    @Autowired
    private GoogleSheetsService googleSheetsService;

    @Autowired
    private ApplicationService applicationService;

    @PostMapping("/sync")
    public ResponseEntity<String> syncApplicationToSheets(@RequestBody String applicationId) {
        Optional<Application> optionalApplication = applicationService.getApplicationById(applicationId);
        if (optionalApplication.isEmpty()) {
            return new ResponseEntity<>("Application not found", HttpStatus.NOT_FOUND);
        }
        Application application = optionalApplication.get();
        try {
            googleSheetsService.appendApplicationToSheet(application);
            return new ResponseEntity<>("Application synced to Google Sheets successfully", HttpStatus.OK);
        } catch (GeneralSecurityException | IOException e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to sync application to Google Sheets: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
*/
