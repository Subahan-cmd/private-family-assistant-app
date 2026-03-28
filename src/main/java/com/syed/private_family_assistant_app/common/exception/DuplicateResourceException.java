package com.syed.private_family_assistant_app.common.exception;

/**
 * Exception thrown when attempting to create a resource that already exists.
 */
public class DuplicateResourceException extends BusinessException {
    /**
	 * 
	 */
	private static final long serialVersionUID = -2328884638969901703L;

	public DuplicateResourceException(String resourceName, String field, String value) {
        super("DUPLICATE_RESOURCE",
                String.format("%s with %s '%s' already exists", resourceName, field, value));
    }

    public DuplicateResourceException(String message) {
        super("DUPLICATE_RESOURCE", message);
    }
}

