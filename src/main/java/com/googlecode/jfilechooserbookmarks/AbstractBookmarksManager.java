/*
 * AbstractBookmarksManager.java
 * Copyright (C) 2013-2015 University of Waikato, Hamilton, New Zealand
 */
package com.googlecode.jfilechooserbookmarks;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Manager for the filechooser bookmarks.
 * 
 * @author  fracpete (fracpete at waikato dot ac dot nz)
 */
public abstract class AbstractBookmarksManager
  implements Serializable {

  /** for serialization. */
  private static final long serialVersionUID = 4461451164139626835L;

  /** the property for the number of bookmarks stored. */
  public final static String BOOKMARK_COUNT = "BookmarkCount";

  /** the property prefix for a bookmark name. */
  public final static String BOOKMARK_PREFIX_NAME = "BookmarkName.";

  /** the property prefix for a bookmark directory. */
  public final static String BOOKMARK_PREFIX_DIR = "BookmarkDir.";
  
  /** the properties. */
  protected java.util.Properties m_Properties;
  
  /** the props handler to use. */
  protected AbstractPropertiesHandler m_Handler;

  /**
   * Default constructor.
   * 
   * @param handler	the handler to use
   */
  protected AbstractBookmarksManager(AbstractPropertiesHandler handler) {
    super();
    m_Handler = handler;
  }

  /**
   * Loads all the bookmarks that are currently stored in the properties.
   * 
   * @return		the current bookmarks
   */
  public synchronized List<Bookmark> load() {
    List<Bookmark>		result;
    java.util.Properties	props;
    int				count;
    int				i;
    Bookmark			bookmark;
    String			name;
    File			dir;
    
    result = new ArrayList<Bookmark>();
    props  = getProperties();
    count  = Integer.parseInt(props.getProperty(BOOKMARK_COUNT, "0"));
    
    for (i = 0; i < count; i++) {
      name     = props.getProperty(BOOKMARK_PREFIX_NAME + i);
      dir      = new File(props.getProperty(BOOKMARK_PREFIX_DIR + i));
      bookmark = new Bookmark(name, dir);
      result.add(bookmark);
    }
    
    return result;
  }
  
  /**
   * Saves all the bookmarks in the properties.
   * 
   * @param bookmarks	the current bookmarks
   * @return            true if successfully saved
   */
  public synchronized boolean save(List<Bookmark> bookmarks) {
    boolean		result;
    Properties		props;
    int			i;
    Bookmark	bookmark;
    
    props = new Properties();
    props.clear();
    props.setProperty(BOOKMARK_COUNT, "" + bookmarks.size());
    
    for (i = 0; i < bookmarks.size(); i++) {
      bookmark = bookmarks.get(i);
      props.setProperty(BOOKMARK_PREFIX_NAME + i, bookmark.getName());
      props.setProperty(BOOKMARK_PREFIX_DIR  + i, bookmark.getDirectory().getAbsolutePath());
    }
    
    result       = m_Handler.saveProperties(props);
    m_Properties = props;
    
    return result;
  }

  /**
   * Returns the underlying properties.
   *
   * @return		the properties
   */
  public synchronized java.util.Properties getProperties() {
    if (m_Properties == null)
      m_Properties = m_Handler.loadProperties();

    return m_Properties;
  }
}
