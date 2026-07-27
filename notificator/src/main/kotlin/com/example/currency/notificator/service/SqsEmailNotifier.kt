package com.example.currency.notificator.service

import com.example.currency.notificator.AwsProperties
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.stereotype.Service
import software.amazon.awssdk.services.sqs.SqsClient
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest

@Service
class SqsEmailNotifier(
    private val sqsClient: SqsClient,
    private val mailSender: JavaMailSender,
    private val awsProperties: AwsProperties
) {
    @Scheduled(fixedDelayString = "\${notificator.poll-interval-ms:3000}")
    fun pollQueue() {
        val response = sqsClient.receiveMessage(
            ReceiveMessageRequest.builder()
                .queueUrl(awsProperties.sqsQueueUrl)
                .maxNumberOfMessages(10)
                .waitTimeSeconds(1)
                .build()
        )

        response.messages().forEach { message ->
            sendEmail(message.body())

            sqsClient.deleteMessage(
                DeleteMessageRequest.builder()
                    .queueUrl(awsProperties.sqsQueueUrl)
                    .receiptHandle(message.receiptHandle())
                    .build()
            )
        }
    }

    private fun sendEmail(payload: String) {
        val email = SimpleMailMessage().apply {
            from = "noreply@currency.local"
            setTo("demo@currency.local")
            subject = "Currency notification"
            text = payload
        }

        mailSender.send(email)
    }
}
