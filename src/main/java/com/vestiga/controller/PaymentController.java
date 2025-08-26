package com.vestiga.controller;

import com.vestiga.dto.PaymentRequest;
import com.vestiga.service.ApplicationService;
// import com.vestiga.service.GoogleSheetsService;
import com.vestiga.service.PayuService;
// import com.vestiga.service.WhatsAppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    // @Autowired
    // private PayuService payuService;

    @Autowired
    private ApplicationService applicationService;

    // @Autowired
    // private GoogleSheetsService googleSheetsService;

    // @Autowired
    // private WhatsAppService whatsAppService;

    @PostMapping("/initiate")
    public ResponseEntity<?> initiatePayment(@RequestBody PaymentRequest paymentRequest) {
        // try {
        //     String txnid = payuService.generateTxnId();
        //     String hash = payuService.generateHash(paymentRequest, txnid);
        //     String paymentUrl = "https://test.payu.in/_payment"; // Use "https://secure.payu.in/_payment" for production

        //     Map<String, String> response = new HashMap<>();
        //     response.put("txnid", txnid);
        //     response.put("hash", hash);
        //     response.put("key", payuService.getPayuKey());
        //     response.put("amount", String.valueOf(paymentRequest.getAmount()));
        //     response.put("productinfo", paymentRequest.getProductInfo());
        //     response.put("firstname", paymentRequest.getFirstName());
        //     response.put("email", paymentRequest.getEmail());
        //     response.put("phone", paymentRequest.getMobile()); // Assuming mobile is part of PaymentRequest or retrieved from Application
        //     response.put("surl", "http://localhost:8080/api/payments/callback");
        //     response.put("furl", "http://localhost:8080/api/payments/callback");
        //     response.put("paymentUrl", paymentUrl);

        //     return new ResponseEntity<>(response, HttpStatus.OK);
        // } catch (Exception e) {
        //     return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        // }
        return new ResponseEntity<>("PayU integration temporarily disabled.", HttpStatus.SERVICE_UNAVAILABLE);
    }

    @PostMapping("/callback")
    public ResponseEntity<String> paymentCallback(@RequestParam Map<String, String> params) {
        // try {
        //     boolean isValidPayment = payuService.verifyPayment(params);

        //     if (isValidPayment && params.get("status").equals("success")) {
        //         String applicationId = params.get("udf1"); // Assuming udf1 stores application ID
        //         applicationService.updateApplicationPaymentStatus(applicationId, "SUCCESS");

        //         // googleSheetsService.appendRow(applicationService.getApplicationById(applicationId).orElse(null));
        //         // whatsAppService.sendConfirmation(applicationService.getApplicationById(applicationId).orElse(null));

        //         return new ResponseEntity<>("Payment Successful and Application Updated!", HttpStatus.OK);
        //     } else {
        //         String applicationId = params.get("udf1");
        //         applicationService.updateApplicationPaymentStatus(applicationId, "FAILED");
        //         return new ResponseEntity<>("Payment Failed or Invalid.", HttpStatus.BAD_REQUEST);
        //     }
        // } catch (Exception e) {
        //     return new ResponseEntity<>("Error processing payment callback: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        // }
        return new ResponseEntity<>("PayU integration temporarily disabled.", HttpStatus.SERVICE_UNAVAILABLE);
    }
}
