/*
 * DefaultFactory.java
 * Copyright (C) 2014 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

/**
 * Default factory for implementations.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class DefaultFactory
  extends AbstractFactory {

  /** for serialization. */
  private static final long serialVersionUID = 6977168963256376965L;
  
  /** the singleton instance of the manager. */
  protected static AbstractBookmarksManager m_Manager;
  
  /**
   * Returns the singleton of the bookmarks manager to use.
   * 
   * @return		the singleton instance
   */
  @Override
  public synchronized AbstractBookmarksManager getBookmarksManager() {
    if (m_Manager == null)
      m_Manager = new DefaultBookmarksManager(newPropertiesHandler());
    return m_Manager;
  }

  /**
   * Returns a new instance of the properties handler to be used.
   * 
   * @return		the handler instance
   */
  @Override
  public AbstractPropertiesHandler newPropertiesHandler() {
    return new DefaultPropertiesHandler();
  }

  /**
   * Returns a new instance of the icon loader to be used.
   * 
   * @return		the loader instance
   */
  @Override
  public AbstractIconLoader newIconLoader() {
    return new DefaultIconLoader();
  }
}
