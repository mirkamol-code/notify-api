package com.mirkamolcode.service;

import com.mirkamolcode.config.HttpClient;
import com.mirkamolcode.dto.DevSmsRequest;
import com.mirkamolcode.dto.DevSmsResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DevSmsService {
    private final HttpClient client;
    @Value("${dev.sms.from}")
    private String from;
    @Value("${dev.sms.callback-url}")
    private String callBackUrl;

    public DevSmsService(HttpClient client) {
        this.client = client;
    }

    public DevSmsResponse sendSms(
            String phone,
            String message) {

        return client.sendSms(
                new DevSmsRequest(
                        phone,
                        message,
                        from,
                        callBackUrl
                )
        );


    }
}
