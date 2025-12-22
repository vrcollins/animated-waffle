package com.branch.github.business.exceptions;

/**
 * <pre>
 * Copyright (c) 2025 Collins Solutions, LLC. All rights reserved.
 *
 * This software is the confidential and proprietary information of Collins Solutions, LLC.
 * ("Confidential Information"). You shall not disclose such
 * Confidential Information and shall use it only in accordance with the terms
 * of the license agreement you entered into with Collins Solutions, LLC.
 *
 * 18-Dec-2025:		Initial Development
 *
 * </pre>
 *
 * @author rcollins
 * @since Java Version 21
 * @version <b>0.1.0</b>
 */
public class InvalidUserException extends Exception {

    private static final long serialVersionUID = -3351578007616998151L;

    /**
     * This constructor produces an exception.
     * There is a predefined message with this constructor
     */
    public InvalidUserException() {
        super("The user is invalid or empty.");
    }

    /**
     * This constructor receives a throwable and produces an
     * exception.  There is a predefined message with this constructor
     * @param cause - throwable object
     */
    public InvalidUserException(final Throwable cause){
        super("The user is invalid or empty.", cause);
    }

    /**
     * This constructor receives a message and a throwable and produces an
     * exception.  The message passed in is appended to the with this constructor
     * @param message
     * @param cause - throwable object
     */
    public InvalidUserException(final String message, final Throwable cause){

        super("The user is invalid or empty: " + message, cause);

    }

}
