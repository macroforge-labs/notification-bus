package com.macroforge.notificationbus.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.notificationbus.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class NotificationbusController {
    private final CoreapiClient coreapiClient;
    public NotificationbusController(String unusedParam, CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getNotificationbus(String unusedParam, @PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
