package com.vestiga.service;

import com.vestiga.dto.PaymentRequest;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
// import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@Data
@Slf4j
public class PayuService {

    // @Value("${PAYU_KEY}")
    private String payuKey = ""; // Default empty string when disabled

    // @Value("${PAYU_SALT}")
    private String payuSalt = ""; // Default empty string when disabled

    public String generateTxnId() {
        // return UUID.randomUUID().toString();
        return "PayU integration temporarily disabled.";
    }

    public String getPayuKey() {
        return payuKey;
    }

    public String hashCal(String str) {
        // byte[] hashseq = str.getBytes();
        // StringBuilder hexString = new StringBuilder();
        // try {
        //     Mac sha512_HMAC = Mac.getInstance("HmacSHA512");
        //     SecretKeySpec secretKey = new SecretKeySpec(payuSalt.getBytes(StandardCharsets.UTF_8), "HmacSHA512");
        //     sha512_HMAC.init(secretKey);
        //     byte[] bytes = sha512_HMAC.doFinal(hashseq);
        //     for (int i = 0; i < bytes.length; i++) {
        //         hexString.append(Integer.toHexString(0xFF & bytes[i]));
        //     }
        // } catch (NoSuchAlgorithmException | InvalidKeyException e) {
        //     log.error("Error while calculating hash: ", e);
        // }
        // return hexString.toString();
        return "PayU integration temporarily disabled.";
    }

    public String generateHash(PaymentRequest paymentRequest, String txnid) {
        // StringBuilder hashSequence = new StringBuilder();
        // hashSequence.append(payuKey).append("|");
        // hashSequence.append(txnid).append("|");
        // hashSequence.append(paymentRequest.getAmount()).append("|");
        // hashSequence.append(paymentRequest.getProductInfo()).append("|");
        // hashSequence.append(paymentRequest.getFirstName()).append("|");
        // hashSequence.append(paymentRequest.getEmail()).append("|");
        // hashSequence.append(paymentRequest.getApplicationId()).append("||||||||||");
        // hashSequence.append(payuSalt);
        // return hashCal(hashSequence.toString());
        return "PayU integration temporarily disabled.";
    }

    public Map<String, String> initiatePayment(String applicationId, double amount, String productInfo, String firstName, String email) {
        // String txnid = generateTxnId();
        // PaymentRequest paymentRequest = new PaymentRequest();
        // paymentRequest.setApplicationId(applicationId);
        // paymentRequest.setAmount(amount);
        // paymentRequest.setProductInfo(productInfo);
        // paymentRequest.setFirstName(firstName);
        // paymentRequest.setEmail(email);
        // String hash = generateHash(paymentRequest, txnid);

        // Map<String, String> params = new HashMap<>();
        // params.put("key", payuKey);
        // params.put("txnid", txnid);
        // params.put("amount", String.valueOf(amount));
        // params.put("productinfo", productInfo);
        // params.put("firstname", firstName);
        // params.put("email", email);
        // params.put("phone", ""); // You might want to pass phone here
        // params.put("surl", "http://localhost:8080/api/payments/callback"); // Success URL
        // params.put("furl", "http://localhost:8080/api/payments/callback"); // Failure URL
        // params.put("hash", hash);
        // params.put("udf1", applicationId);
        // params.put("action", "https://test.payu.in/_payment"); // PayU Test URL
        // return params;
        return new HashMap<String, String>() {{ put("status", "PayU integration temporarily disabled."); }};
    }

    public boolean verifyPayment(Map<String, String> payuResponse) {
        // String status = payuResponse.get("status");
        // String txnid = payuResponse.get("txnid");
        // String amount = payuResponse.get("amount");
        // String productInfo = payuResponse.get("productinfo");
        // String firstName = payuResponse.get("firstname");
        // String email = payuResponse.get("email");
        // String key = payuResponse.get("key");
        // String hash = payuResponse.get("hash");
        // String udf1 = payuResponse.get("udf1");

        // StringBuilder hashSequence = new StringBuilder();
        // hashSequence.append(payuSalt).append("|").append(status).append("|").append("udf2||||udf3||udf4||udf5|");
        // hashSequence.append("udf1").append(udf1).append("|email|").append(email).append("|firstname|").append(firstName).append("|productinfo|").append(productInfo).append("|amount|").append(amount).append("|txnid|").append(txnid).append("|").append(key);

        // String expectedHash = hashCal(hashSequence.toString());

        // return expectedHash.equals(hash) && status.equals("success");
        return false;
    }
}
