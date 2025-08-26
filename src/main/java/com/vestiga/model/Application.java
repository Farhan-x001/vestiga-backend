package com.vestiga.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "applications")
public class Application {
    @Id
    private String id;
    private String name;
    private String idNumber;
    private String address;
    private String mobile;
    private String email;
    private String photo;
    private String paymentStatus; // e.g., PENDING, SUCCESS, FAILED
}
