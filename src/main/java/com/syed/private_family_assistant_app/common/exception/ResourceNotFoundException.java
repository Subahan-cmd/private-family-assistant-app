package com.syed.private_family_assistant_app.common.exception;

/**
 * Exception thrown when a requested resource is not found.
 */
public class ResourceNotFoundException extends BusinessException {
    /**
	 * 
	 */
	private static final long serialVersionUID = -1504363763858502141L;

	public ResourceNotFoundException(String resourceName, String identifier) {
        super("RESOURCE_NOT_FOUND",
                String.format("%s with identifier '%s' not found", resourceName, identifier));
    }

    public ResourceNotFoundException(String message) {
        super("RESOURCE_NOT_FOUND", message);
    }
}

