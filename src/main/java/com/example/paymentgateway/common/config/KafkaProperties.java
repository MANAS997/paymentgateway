package com.example.paymentgateway.common.config;

import com.example.paymentgateway.common.enums.EventAggregateType;

import java.util.HashMap;
import java.util.Map;

public class KafkaProperties {

    private Map<String, String> topics = new HashMap<>();

    public String topicFor(EventAggregateType aggregateType) {
        String topic = topics.get(aggregateType.name().toLowerCase());
        if (topic == null) {
            throw new IllegalStateException("No Kafka topic is configured for aggregateType: "+aggregateType);
        }
        return topic;
    }
}
