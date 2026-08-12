package com.mirkamolcode.config;

import com.mirkamolcode.dto.DevSmsRequest;
import com.mirkamolcode.dto.DevSmsResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/send_sms.php")
public interface HttpClient {
    @PostExchange
    DevSmsResponse sendSms(@RequestBody DevSmsRequest request);
}
