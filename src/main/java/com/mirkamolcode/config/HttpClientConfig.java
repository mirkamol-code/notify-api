package com.mirkamolcode.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.support.RestClientHttpServiceGroupConfigurer;
import org.springframework.web.service.registry.ImportHttpServices;

@Configuration
@ImportHttpServices(
        group = "devSms",
       types = HttpClient.class
)
public class HttpClientConfig {
    @Value("${dev.sms.token}")
    private String devSmsToken;

    @Value("${dev.sms.base-url}")
    private String devSmsUrl;

    @Bean
    RestClientHttpServiceGroupConfigurer groupConfigurer(){
        return groups -> {
            groups
                    .filterByName("devSms")

                    .forEachClient((g, builder) ->{
                        builder.baseUrl(devSmsUrl)
                                .defaultHeader("Authorization", "Bearer " + devSmsToken)
                                .build();
                    });

            };

        }
    }
