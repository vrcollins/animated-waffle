package com.branch.github.business.service;

import java.util.HashSet;
import java.util.SequencedSet;
import java.util.Set;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.branch.github.business.exceptions.InvalidUserException;
import com.branch.github.business.exceptions.UserNotFoundException;
import com.branch.github.business.interfaces.IExtricateManager;
import com.branch.github.business.interfaces.IRepositoryService;
import com.branch.github.business.interfaces.IUserService;
import com.branch.github.client.response.Repository;
import com.branch.github.client.response.UserResponse;
import com.branch.github.resources.response.ExtricateResponse;
import com.branch.github.resources.response.UserRepository;

import lombok.RequiredArgsConstructor;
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
 * 19-Dec-2025:		Initial Development
 *
 * </pre>
 *
 * @author rcollins
 * @since Java Version 21
 * @version <b>0.1.0</b>
 */
@RequiredArgsConstructor
@Service(value = "extricateManager")
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
@Slf4j
public class ExtricateManager implements IExtricateManager {

    private final IUserService userService;
    private final IRepositoryService repoService;

    /**
     * @see com.branch.github.business.interfaces.IExtricateManager#retrieveGitHubUser(String)
     */
    @Cacheable("extricate")
    @Override
    public ExtricateResponse retrieveGitHubUser(final String username)
            throws UserNotFoundException, InvalidUserException {

        if (null != username) {

            //  Retrieve the user
            UserResponse user = this.userService.retrieveUser(username);

            //  Retrieve the user repository information
            SequencedSet<Repository> repos = this.repoService.retrieveRepositories(username);

            //  Create the response and return it
            return this.createResponse(user, repos);
        }
        else {
            log.warn("ExtricateManager: User is invalid, null, or blank - " + username);
            throw new InvalidUserException();
        }
    }

    protected ExtricateResponse createResponse(final UserResponse user, final SequencedSet<Repository> repos) {

        final ExtricateResponse theResponse = new ExtricateResponse();
        final Set<UserRepository> repositories = new HashSet<>();

        theResponse.setAvatar(user.getAvatarUrl());
        theResponse.setCreatedAt(user.getCreatedAt());
        theResponse.setDisplayName(user.getName());
        theResponse.setEmail(user.getEmail());
        theResponse.setGeoLocation(user.getLocation());
        theResponse.setUrl(user.getUrl());
        theResponse.setUserName(user.getLogin());

        for (Repository r : repos) {

            UserRepository repo = new UserRepository();
            repo.setName(r.getName());
            repo.setUrl(r.getUrl());

            repositories.add(repo);
        }

        theResponse.setRepos(repositories);
        return theResponse;

    }

}
