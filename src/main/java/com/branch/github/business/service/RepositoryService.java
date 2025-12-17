package com.branch.github.business.service;

import java.util.SequencedSet;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.branch.github.business.interfaces.IRepositoryService;
import com.branch.github.client.response.Repository;
import com.branch.github.client.rest.IGitHubClient;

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
@Service(value = "repositoryService")
@Scope(value = ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class RepositoryService implements IRepositoryService {

    @Autowired
    private IGitHubClient gclient;

    /**
     * @see com.branch.github.business.interfaces.IRepositoryService#retrieveRepositories(String)
     */
    @Override
    public SequencedSet<Repository> retrieveRepositories(final String username) {

        SequencedSet<Repository> repo = this.gclient.retrieveUserRepository(username);
        return repo;
    }

}
