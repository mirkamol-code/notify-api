package com.mirkamolcode.controller;

import com.mirkamolcode.dto.DevSmsRequest;
import com.mirkamolcode.dto.DevSmsResponse;
import com.mirkamolcode.config.HttpClient;
import com.mirkamolcode.service.DevSmsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sms")
public class SmsController {
    private final DevSmsService smsService;

    public SmsController(DevSmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping
    public DevSmsResponse sendSms(
            @RequestBody DevSmsRequest request
    ) {
        return smsService.sendSms(
                request.phone(),
                request.message()
        );
    }
}
