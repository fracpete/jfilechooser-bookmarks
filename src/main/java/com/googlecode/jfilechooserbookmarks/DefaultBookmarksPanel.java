/*
 * DefaultBookmarksPanel.java
 * Copyright (C) 2014 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

/**
 * Uses the {@link DefaultFactory} as setup.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class DefaultBookmarksPanel
  extends AbstractBookmarksPanel {
  
  /** for serialization. */
  private static final long serialVersionUID = 5409354653351018163L;

  /**
   * Creates a new instance of the factory.
   * 
   * @return		the factory
   */
  @Override
  protected AbstractFactory newFactory() {
    return new DefaultFactory();
  }
}
