package com.branch.github.configuration;

import org.springframework.boot.context.properties.ConfigurationProperties;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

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
@Getter
@Setter
@ToString
@EqualsAndHashCode
@NoArgsConstructor
@ConfigurationProperties(prefix = "feign.client.branch")
public class ClientConfigProperties {

    private String url;
    private boolean decode404 = false;
    private int connectTimeout = 5000;
    private int readTimeout = 5000;
    private String loggerLevel = "FULL";

}
