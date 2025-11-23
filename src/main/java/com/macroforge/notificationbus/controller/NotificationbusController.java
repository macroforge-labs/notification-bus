package com.macroforge.notificationbus.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.notificationbus.client.CoreapiClient;
@RestController
@RequestMapping("/notificationbus")
public class NotificationbusController {
    private final CoreapiClient coreapiClient;
    public NotificationbusController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getNotificationbus(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "notification-bus data for ID: " + id;
    }
}
