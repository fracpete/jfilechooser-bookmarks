/*
 * DefaultPropertiesHandler.java
 * Copyright (C) 2014 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

import java.io.File;

/**
 * Default properties handler. Stores the bookmarks in the user's home
 * directory in directory {@link #DIR} as file {@link #FILENAME}.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class DefaultPropertiesHandler
  extends AbstractPropertiesHandler {

  /** for serialization. */
  private static final long serialVersionUID = -5922757670010317114L;

  /** the dir to store the bookmarks in. */
  public final static String DIR = ".jfcb";

  /** the properties to store the bookmarks in. */
  public final static String FILENAME = "FileChooserBookmarks.props";

  /**
   * Returns the filename for the properties.
   * 
   * @return		the filename
   */
  @Override
  protected String getFilename() {
    return System.getProperty("user.home") + File.separator + DIR + File.separator + FILENAME;
  }
}
