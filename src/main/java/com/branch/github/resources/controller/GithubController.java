package com.branch.github.resources.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.branch.github.business.exceptions.InvalidUserException;
import com.branch.github.business.exceptions.UserNotFoundException;
import com.branch.github.business.interfaces.IExtricateManager;
import com.branch.github.resources.response.ExtricateResponse;

/**
 * <pre>
 * Copyright (c) 2025 Collins Solutions, LLC. All rights reserved.
 *
 * This software is the confidential and proprietary information of Collins Solutions, LLC.
 * ("Confidential Information"). You shall not disclose such
 * Confidential Information and shall use it only in accordance with the terms
 * of the license agreement you entered into with Collins Solutions, LLC.
 *
 * 22-Dec-2025:		Initial Development
 *
 * </pre>
 *
 * @author rcollins
 * @since Java Version 21
 * @version <b>0.1.0</b>
 */
@RestController
public class GithubController {

    @Autowired
    @Qualifier("extricateManager")
    private IExtricateManager manager;


    /**
     * This method Gets the Github information from the webservice
     * @param username - user passed in
     * @return JSON
     */
    @GetMapping("/getuser/{username}")
    public ResponseEntity<Object> returnGithubAccount(@PathVariable final String username ){

        try {
            ExtricateResponse theResponse = this.manager.retrieveGitHubUser(username);
            return ResponseEntity.ok(theResponse);
        }
        catch (UserNotFoundException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.NOT_FOUND);
        }
        catch (InvalidUserException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

}
