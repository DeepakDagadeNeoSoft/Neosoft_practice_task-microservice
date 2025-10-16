package com.neosoft.admin.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "client")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String clientId;

    private String clientSecret;

    private String publicKey;   // Store Base64 encoded public key
    private String privateKey;  // Store Base64 encoded private key

    private String redirectUri;

    private String grantType;   // e.g., "authorization_code,password,refresh_token"

    private String scopes;      // e.g., "read,write"
}