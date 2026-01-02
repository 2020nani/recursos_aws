package com.example.handler;

import jakarta.enterprise.context.ApplicationScoped;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.net.URI;

@ApplicationScoped
public class S3StorageService {

    private final S3Client s3;

    public S3StorageService() {
        this.s3 = S3Client.builder()
                .endpointOverride(URI.create("http://localstack:4566"))
                .region(Region.US_EAST_1)
                .credentialsProvider(
                        StaticCredentialsProvider.create(
                                AwsBasicCredentials.create("test", "test")
                        )
                )
                .serviceConfiguration(
                        S3Configuration.builder()
                                .pathStyleAccessEnabled(true)   // 🔥 ISTO RESOLVE
                                .build()
                )
                .build();

    }

    public String salvarJson(String bucket, String key, String json) {
        PutObjectRequest req = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType("application/json")
                .build();

        s3.putObject(req, RequestBody.fromString(json));
        String url = "https://" + bucket + ".s3.amazonaws.com/" + key;

        return url;
    }
}

