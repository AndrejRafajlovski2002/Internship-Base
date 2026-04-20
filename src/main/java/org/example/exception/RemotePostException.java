package org.example.exception;

/**
 * Failure while fetching or parsing a remote post preview (HTTP, timeout, or malformed payload).
 */
public final class RemotePostException extends RuntimeException {

    public RemotePostException(String message) {
        super(message);
    }

    public RemotePostException(String message, Throwable cause) {
        super(message, cause);
    }
}
