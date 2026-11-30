package dev.watchlog;

/** Base class for every SDK-defined exception. */
public class WatchlogException extends RuntimeException {
  private static final long serialVersionUID = 1L;

  /** Creates the exception. */
  public WatchlogException(String message, Throwable cause) {
    super(message, cause);
  }
}
