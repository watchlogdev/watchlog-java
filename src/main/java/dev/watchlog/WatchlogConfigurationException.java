package dev.watchlog;

/** The client configuration is missing or unusable. */
public final class WatchlogConfigurationException extends WatchlogException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public WatchlogConfigurationException(String message) {
    super(message, null);
  }

  /** Creates the exception with a cause. */
  public WatchlogConfigurationException(String message, Throwable cause) {
    super(message, cause);
  }
}
