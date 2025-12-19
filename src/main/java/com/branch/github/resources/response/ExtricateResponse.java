package com.branch.github.resources.response;

import java.io.Serializable;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * <pre>
 * Copyright (c) 2025 Collins Solutions, LLC. All rights reserved.
 *
 * This software is the confidential and proprietary information of Collins Solutions, LLC.
 * ("Confidential Information"). You shall not disclose such
 * Confidential Information and shall use it only in accordance with the terms
 * of the license agreement you entered into with Collins Solutions, LLC.
 *
 * 19-Dec-2025:		Initial Development
 *
 * </pre>
 *
 * @author rcollins
 * @since Java Version 21
 * @version <b>0.1.0</b>
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserResponse implements Serializable {

    private static final long serialVersionUID = -3820392748181086002L;

    @JsonProperty("user_name")
    public String userName;

    @JsonProperty("display_name")
    public String displayName;

    @JsonProperty("avatar")
    public String avatar;

    @JsonProperty("geo_location")
    public String geoLocation;

    @JsonProperty("email")
    public Object email;

    @JsonProperty("url")
    public String url;

    @JsonProperty("created_at")
    public String createdAt;

    @JsonProperty("repos")
    public Set<Repository> repos;

}
