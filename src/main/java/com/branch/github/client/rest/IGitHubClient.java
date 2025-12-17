package com.branch.github.client.rest;

import java.util.SequencedSet;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.branch.github.client.response.Repository;
import com.branch.github.client.response.UserResponse;
import com.branch.github.configuration.ClientConfiguration;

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
@FeignClient(name = "branch",
    configuration = ClientConfiguration.class,
    url = "${feign.client.branch.url}")
public interface IGitHubClient {

    /**
     * This method will retrieve the user from the github
     * datasource using the username passed in
     * @param username
     * @return UserResponse object
     */
    @GetMapping("/{username}")
    UserResponse retrieveUser(@PathVariable("username") final String username);

    /**
     * This method will retrieve the repositories for the user
     * from github based on the username passed in
     * @param username
     * @return SequencedSet of Repositories
     */
    @GetMapping("/{username}/repos")
    SequencedSet<Repository> retrieveUserRepository(@PathVariable("username") final String username);

}
