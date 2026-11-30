package dev.watchlog;

/** The request failed before a complete HTTP response was received (network error, timeout). */
public final class WatchlogTransportException extends WatchlogException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public WatchlogTransportException(String message, Throwable cause) {
    super(message, cause);
  }
}
