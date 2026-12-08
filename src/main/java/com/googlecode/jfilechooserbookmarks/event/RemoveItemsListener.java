/*
 * RemoveItemsListener.java
 * Copyright (C) 2011-2014 University of Waikato, Hamilton, New Zealand
 */

package com.googlecode.jfilechooserbookmarks.event;

/**
 * For classes that listen to item removals.
 *
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public interface RemoveItemsListener {

  /**
   * Gets called when items are to be removed.
   *
   * @param e		the generated event
   */
  public void removeItems(RemoveItemsEvent e);
}
