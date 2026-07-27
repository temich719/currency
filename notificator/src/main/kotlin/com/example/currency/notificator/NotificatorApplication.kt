package com.example.currency.notificator

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.ConfigurationProperties
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.scheduling.annotation.EnableScheduling
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider
import software.amazon.awssdk.regions.Region
import software.amazon.awssdk.services.sqs.SqsClient
import java.net.URI

@SpringBootApplication
@EnableScheduling
@EnableConfigurationProperties(AwsProperties::class)
class NotificatorApplication

fun main(args: Array<String>) {
    runApplication<NotificatorApplication>(*args)
}

@ConfigurationProperties(prefix = "aws")
data class AwsProperties(
    val region: String,
    val accessKey: String,
    val secretKey: String,
    val endpoint: String,
    val sqsQueueUrl: String
)

@Configuration
class AwsConfig {
    @Bean
    fun sqsClient(properties: AwsProperties): SqsClient = SqsClient.builder()
        .region(Region.of(properties.region))
        .endpointOverride(URI.create(properties.endpoint))
        .credentialsProvider(
            StaticCredentialsProvider.create(
                AwsBasicCredentials.create(properties.accessKey, properties.secretKey)
            )
        )
        .build()
}
