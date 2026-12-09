package com.aaronspage.video_hoster.exception;

public class StorageException extends RuntimeException {
    public StorageException(String message) {
    super(message);
  }

  public StorageException(String message, Throwable cause) {
    super(message, cause);
  }
}
