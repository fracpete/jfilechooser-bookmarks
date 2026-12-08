/*
 * Default.java
 * Copyright (C) 2014 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks.example;

import java.io.File;

import javax.swing.JFileChooser;

import com.googlecode.jfilechooserbookmarks.DefaultBookmarksPanel;

/**
 * Example class that demonstrates the use of the bookmarks manager.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public class Default {
  public static void main(String[] args) throws Exception {
    JFileChooser chooser = new JFileChooser();
    chooser.setMultiSelectionEnabled(true);
    chooser.setAcceptAllFileFilterUsed(true);
    DefaultBookmarksPanel panel = new DefaultBookmarksPanel();
    // the panel needs to know which JFileChooser to notify when the user
    // selects a bookmark and the current directory needs to change
    panel.setOwner(chooser);
    chooser.setAccessory(panel);
    int retVal = chooser.showOpenDialog(null);
    if (retVal == JFileChooser.APPROVE_OPTION) {
      for (File file: chooser.getSelectedFiles())
	System.out.println(file);
    }
  }
}
