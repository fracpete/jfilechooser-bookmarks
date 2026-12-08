/*
 * AbstractFactory.java
 * Copyright (C) 2014 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

import java.io.Serializable;

/**
 * Ancestor for factory classes.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public abstract class AbstractFactory
  implements Serializable {

  /** for serialization. */
  private static final long serialVersionUID = 6161600192296289858L;

  /**
   * Returns the singleton of the bookmarks manager to use.
   * 
   * @return		the singleton instance
   */
  public abstract AbstractBookmarksManager getBookmarksManager();

  /**
   * Returns a new instance of the properties handler to be used.
   * 
   * @return		the handler instance
   */
  public abstract AbstractPropertiesHandler newPropertiesHandler();

  /**
   * Returns a new instance of the icon loader to be used.
   * 
   * @return		the loader instance
   */
  public abstract AbstractIconLoader newIconLoader();
}
