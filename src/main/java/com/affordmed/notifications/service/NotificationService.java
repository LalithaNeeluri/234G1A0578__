package com.affordmed.notifications.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NotificationService {

    private final RestTemplate restTemplate;

    public NotificationService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Map<String, Object>> getLatestNotifications() {

        String apiUrl =
                "http://4.224.186.213/evaluation-service/notifications";

        Map response =
                restTemplate.getForObject(apiUrl, Map.class);

        List<Map<String, Object>> notifications =
                (List<Map<String, Object>>) response.get("notifications");

        return notifications.stream()
                .sorted((first, second) ->
                        second.get("Timestamp")
                                .toString()
                                .compareTo(
                                        first.get("Timestamp").toString()
                                ))
                .limit(10)
                .collect(Collectors.toList());
    }
}