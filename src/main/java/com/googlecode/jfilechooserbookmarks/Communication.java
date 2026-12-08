/*
 * Communication.java
 * Copyright (C) 2022 University of Waikato, Hamilton, New Zealand
 */

package com.googlecode.jfilechooserbookmarks;

import java.beans.PropertyChangeListener;
import java.io.File;

/**
 * Interface for communication implementations between widget and bookmarks.
 *
 * @author fracpete (fracpete at waikato dot ac dot nz)
 */
public interface Communication {

  /**
   * Sets the current directory.
   *
   * @param dir		the directory to use
   */
  public void setCurrentDirectory(File dir);

  /**
   * Returns the current directory.
   *
   * @return		the directory in use
   */
  public File getCurrentDirectory();

  /**
   * Returns all the selected files.
   *
   * @return		the currently selected files
   */
  public File[] getSelectedFiles();

  /**
   * Scrolls the specified file into view
   *
   * @param f		the file to scroll into view
   */
  public void ensureFileIsVisible(File f);

  /**
   * Adds the property change listener.
   *
   * @param l		the listener to add
   */
  public void addPropertyChangeListener(PropertyChangeListener l);

  /**
   * Removes the property change listener.
   *
   * @param l		the listener to remove
   */
  public void removePropertyChangeListener(PropertyChangeListener l);
}
