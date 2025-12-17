package com.branch.github.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fasterxml.jackson.databind.ObjectMapper;

import feign.RequestInterceptor;
import feign.codec.Decoder;
import feign.codec.Encoder;
import feign.jackson.JacksonDecoder;
import feign.jackson.JacksonEncoder;

/**
 * <pre>
 * Copyright (c) 2025 Collins Solutions, LLC. All rights reserved.
 *
 * This software is the confidential and proprietary information of Collins Solutions, LLC.
 * ("Confidential Information"). You shall not disclose such
 * Confidential Information and shall use it only in accordance with the terms
 * of the license agreement you entered into with Collins Solutions, LLC.
 *
 * 17-Dec-2025:		Initial Development
 *
 * </pre>
 *
 * @author rcollins
 * @since Java Version 21
 * @version <b>0.1.0</b>
 */
@Configuration
@EnableConfigurationProperties(ClientConfigProperties.class)
public class ClientConfiguration {

    @Autowired
    private ClientConfigProperties props;

    /**
     * This bean object is the JSON decoder used by FeignClient
     * @param objectMapper - Jackson ObjectMapper
     * @return Decoder object
     */
    @Bean
    Decoder decoder(final ObjectMapper objectMapper) {
        return new JacksonDecoder(objectMapper);
    }

    /**
     * This bean object is the JSON encoder used by FeignClient
     * @param objectMapper - Jackson ObjectMapper
     * @return Encoder object
     */
    @Bean
    Encoder encoder(final ObjectMapper objectMapper) {
        return new JacksonEncoder(objectMapper);
    }


    /**
     * This method returns the object mapper used by FeignClient
     * @return ObjectMapper object
     */
    @Bean
    ObjectMapper objectMapper(){
        return new ObjectMapper();
    }

    /**
     * This method returns the headers used in requests for the FeignClient
     * @return RequestInterceptor object
     */
    @Bean
    RequestInterceptor requestInterceptor() {

        return requestTemplate -> {
            requestTemplate.header("Content-Type", "application/json");
        };
    }
}
