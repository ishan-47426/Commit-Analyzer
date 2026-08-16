package com.velocityanalyzer.service;

import com.velocityanalyzer.dto.GithubPayloadDTO;

public interface MessageQueueDispatcher {
    /**
     * Pushes the incoming GitHub event into a message queue buffer.
     * @param payload The webhook payload to be queued.
     */
    void enqueueEvent(GithubPayloadDTO payload);
}