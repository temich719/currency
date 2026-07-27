//package com.example.currency.core.config
//
//import org.springframework.boot.context.properties.EnableConfigurationProperties
//import org.springframework.context.annotation.Bean
//import org.springframework.context.annotation.Configuration
//import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
//import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
//import software.amazon.awssdk.regions.Region
//import software.amazon.awssdk.services.s3.S3Client
//import software.amazon.awssdk.services.sqs.SqsClient
//import java.net.URI
//
//@Configuration
//@EnableConfigurationProperties(AwsProperties::class)
//class AwsClientsConfig {
//
//    @Bean
//    fun s3Client(properties: AwsProperties): S3Client = S3Client.builder()
//        .region(Region.of(properties.region))
//        .endpointOverride(URI.create(properties.endpoint))
//        .credentialsProvider(
//            StaticCredentialsProvider.create(
//                AwsBasicCredentials.create(properties.accessKey, properties.secretKey)
//            )
//        )
//        .forcePathStyle(true)
//        .build()
//
//    @Bean
//    fun sqsClient(properties: AwsProperties): SqsClient = SqsClient.builder()
//        .region(Region.of(properties.region))
//        .endpointOverride(URI.create(properties.endpoint))
//        .credentialsProvider(
//            StaticCredentialsProvider.create(
//                AwsBasicCredentials.create(properties.accessKey, properties.secretKey)
//            )
//        )
//        .build()
//}
