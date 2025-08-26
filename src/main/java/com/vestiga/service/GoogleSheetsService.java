/*
package com.vestiga.service;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.json.JsonFactory;
import com.google.api.client.json.gson.GsonFactory;
import com.google.api.services.sheets.v4.Sheets;
import com.google.api.services.sheets.v4.SheetsScopes;
import com.google.api.services.sheets.v4.model.AppendValuesResponse;
import com.google.api.services.sheets.v4.model.ValueRange;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.GoogleCredentials;
import com.vestiga.model.Application;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.List;

@Service
public class GoogleSheetsService {

    @Value("${sheets.spreadsheet_id}")
    private String spreadsheetId;

    @Value("${sheets.application_name}")
    private String applicationName;

    @Value("${sheets.credentials_path}")
    private String credentialsPath;

    private Sheets sheetsService;

    private Sheets getSheetsService() throws GeneralSecurityException, IOException {
        if (sheetsService == null) {
            GoogleCredentials credentials = GoogleCredentials.fromStream(new FileInputStream(credentialsPath))
                    .createScoped(Collections.singleton(SheetsScopes.SPREADSHEETS));
            HttpRequestInitializer requestInitializer = new HttpCredentialsAdapter(credentials);

            JsonFactory jsonFactory = GsonFactory.getDefaultInstance();
            sheetsService = new Sheets.Builder(GoogleNetHttpTransport.newTrustedTransport(), jsonFactory, requestInitializer)
                    .setApplicationName(applicationName)
                    .build();
        }
        return sheetsService;
    }

    public void appendApplicationToSheet(Application application) throws GeneralSecurityException, IOException {
        Sheets service = getSheetsService();
        String range = "Sheet1!A:G"; // Assuming columns A-G for application data

        List<List<Object>> values = List.of(
                List.of(
                        application.getId(),
                        application.getName(),
                        application.getIdNumber(),
                        application.getAddress(),
                        application.getMobile(),
                        application.getEmail(),
                        application.getPaymentStatus()
                )
        );

        ValueRange body = new ValueRange().setValues(values);
        AppendValuesResponse result = service.spreadsheets().values().append(spreadsheetId, range, body)
                .setValueInputOption("RAW")
                .execute();
        System.out.printf("%d cells appended.", result.getUpdates().getUpdatedCells());
    }
}
*/
