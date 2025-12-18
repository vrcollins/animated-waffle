package com.branch.github.business.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.SequencedSet;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

import com.branch.github.business.exceptions.InvalidUserException;
import com.branch.github.business.exceptions.UserNotFoundException;
import com.branch.github.business.interfaces.IRepositoryService;
import com.branch.github.client.response.Repository;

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
@TestPropertySource(locations="classpath:test.properties")
@SpringBootTest(classes = com.branch.github.Application.class)
public class RepositoryServiceTest {

    @Autowired
    @Qualifier("repositoryService")
    private IRepositoryService service;

    String goodUser = "vrcollins";
    String badUser = "lJK;HDSPHUAP";
    String nullUser = null;

    @Test
    void retrieveRepositoriesSuccess() throws UserNotFoundException, InvalidUserException {

        SequencedSet<Repository> response = this.service.retrieveRepositories(goodUser);
        assertNotNull(response);
    }


    @Test
    void retrieveUserNotFound(){

        assertThrows(UserNotFoundException.class, () -> {
            this.service.retrieveRepositories(badUser);
        });
    }

    @Test
    void retrieveInvalidUser(){

        assertThrows(InvalidUserException.class, () -> {
            this.service.retrieveRepositories(nullUser);
        });
    }
}
