/*
 * DefaultBookmarksManager.java
 * Copyright (C) 2013-2014 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

/**
 * Default manager for the filechooser bookmarks.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class DefaultBookmarksManager
  extends AbstractBookmarksManager {

  /** for serialization. */
  private static final long serialVersionUID = 4461451164139626835L;

  /**
   * Default constructor.
   * 
   * @param handler	the handler to use
   */
  public DefaultBookmarksManager(AbstractPropertiesHandler handler) {
    super(handler);
  }
}
