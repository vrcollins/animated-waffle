package com.branch.github.business.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.branch.github.business.exceptions.InvalidUserException;
import com.branch.github.business.exceptions.UserNotFoundException;
import com.branch.github.business.interfaces.IUserService;
import com.branch.github.client.response.UserResponse;
import com.branch.github.client.rest.IGitHubClient;

import lombok.extern.slf4j.Slf4j;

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
@Service(value = "userService")
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Slf4j
public class UserService implements IUserService{

    @Autowired
    private IGitHubClient gclient;

    /**
     * @see com.branch.github.business.interfaces.IUserService#retrieveUser(String)
     */
    @Override
    public UserResponse retrieveUser(final String username) throws UserNotFoundException, InvalidUserException {

        if (null == username || username.isEmpty() || username.isBlank()) {
            log.warn("UserService: User is invalid, null, or blank - " + username);
            throw new InvalidUserException();
        }

        try {
            return this.gclient.retrieveUser(username);
        }
        catch(feign.FeignException.NotFound ex) {
            log.info("UserService: User Not Found - " + username + " : " + ex.getLocalizedMessage());
            throw new UserNotFoundException(ex);
        }
    }

}
