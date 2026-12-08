/*
 * JFileChooserCommunication.java
 * Copyright (C) 2022 University of Waikato, Hamilton, New Zealand
 */

package com.googlecode.jfilechooserbookmarks;

import javax.swing.JFileChooser;
import java.beans.PropertyChangeListener;
import java.io.File;

/**
 * JFileChooser implementation.
 *
 * @author fracpete (fracpete at waikato dot ac dot nz)
 */
public class JFileChooserCommunication
  implements Communication {

  /** the underlying chooser. */
  protected JFileChooser m_Chooser;

  /**
   * Initializes the communication.
   *
   * @param chooser	the underlying file chooser
   */
  public JFileChooserCommunication(JFileChooser chooser) {
    m_Chooser = chooser;
  }

  /**
   * Sets the current directory.
   *
   * @param dir the directory to use
   */
  @Override
  public void setCurrentDirectory(File dir) {
    m_Chooser.setCurrentDirectory(dir);
  }

  /**
   * Returns the current directory.
   *
   * @return the directory in use
   */
  @Override
  public File getCurrentDirectory() {
    return m_Chooser.getCurrentDirectory();
  }

  /**
   * Returns all the selected files.
   *
   * @return the currently selected files
   */
  @Override
  public File[] getSelectedFiles() {
    return m_Chooser.getSelectedFiles();
  }

  /**
   * Scrolls the specified file into view
   *
   * @param f the file to scroll into view
   */
  @Override
  public void ensureFileIsVisible(File f) {
    m_Chooser.ensureFileIsVisible(f);
  }

  /**
   * Adds the property change listener.
   *
   * @param l		the listener to add
   */
  public void addPropertyChangeListener(PropertyChangeListener l) {
    m_Chooser.addPropertyChangeListener(l);
  }

  /**
   * Removes the property change listener.
   *
   * @param l		the listener to remove
   */
  public void removePropertyChangeListener(PropertyChangeListener l) {
    m_Chooser.removePropertyChangeListener(l);
  }
}
