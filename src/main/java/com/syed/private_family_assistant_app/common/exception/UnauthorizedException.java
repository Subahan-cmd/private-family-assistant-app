package com.syed.private_family_assistant_app.common.exception;

/**
 * Exception thrown for authorization failures.
 */
public class UnauthorizedException extends BusinessException {
    /**
	 * 
	 */
	private static final long serialVersionUID = -5564832156512220939L;

	public UnauthorizedException(String message) {
        super("UNAUTHORIZED", message);
    }
}

