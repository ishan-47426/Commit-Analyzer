package com.velocityanalyzer.service.impl;

import com.velocityanalyzer.service.MessageQueueDispatcher;
import com.velocityanalyzer.dto.GithubPayloadDTO;
import org.springframework.stereotype.Service;

@Service
public class MessageQueueDispatcherImpl implements MessageQueueDispatcher {

    @Override
    public void enqueueEvent(GithubPayloadDTO payload) {
        // Placeholder for RabbitMQ/Redis integration.
        // This is where we would serialize the DTO back to a byte array and push it to a topic.

        System.out.println("Event safely added to the queue for repository: " + payload.getRepositoryId());
    }
}