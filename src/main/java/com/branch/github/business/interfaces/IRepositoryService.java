package com.branch.github.business.interfaces;

import java.util.SequencedSet;

import com.branch.github.business.exceptions.InvalidUserException;
import com.branch.github.business.exceptions.UserNotFoundException;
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
public interface IRepositoryService {

    /**
     * This method will retrieve the github repositories for the
     * user passed in
     * @param username - github username
     * @return SequencedSet of repositories for the user
     * @throws UserNotFoundException
     */
    public SequencedSet<Repository> retrieveRepositories(final String username) throws UserNotFoundException, InvalidUserException;
}
