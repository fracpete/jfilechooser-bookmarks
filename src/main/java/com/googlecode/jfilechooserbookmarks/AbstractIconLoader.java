/*
 * AbstractIconLoader.java
 * Copyright (C) 2014-2016 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

import javax.swing.ImageIcon;
import java.io.Serializable;

/**
 * Loads the icons for the buttons.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public abstract class AbstractIconLoader
  implements Serializable {

  /** for serialization. */
  private static final long serialVersionUID = 8151622241295547615L;

  /**
   * Returns the "down" icon.
   * 
   * @return		the icon
   */
  public abstract ImageIcon getDown();

  /**
   * Returns the "up" icon.
   * 
   * @return		the icon
   */
  public abstract ImageIcon getUp();

  /**
   * Returns the "add" icon.
   * 
   * @return		the icon
   */
  public abstract ImageIcon getAdd();

  /**
   * Returns the "remove" icon.
   * 
   * @return		the icon
   */
  public abstract ImageIcon getRemove();

  /**
   * Returns the "rename" icon.
   * 
   * @return		the icon
   */
  public abstract ImageIcon getRename();

  /**
   * Returns the "copy" icon.
   *
   * @return		the icon
   */
  public abstract ImageIcon getCopy();

  /**
   * Returns the "paste" icon.
   *
   * @return		the icon
   */
  public abstract ImageIcon getPaste();
}
