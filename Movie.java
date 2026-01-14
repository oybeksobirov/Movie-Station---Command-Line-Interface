/*
	Name(s): Joseph, Artem, Jonathan, Oybek
	Program Name: Movie
	Date: 12/16/2025
	Description: This program creates a Movie object, which contains a title in the form of a string, a release date in the form of an integer (format YYYYMMDD), a unique ID (as described in the IDManager class), a popularity score, and a boolean stating whether or not the movie is available. Overall, the class helps create the data for every movie object added to our network.
*/

import java.io.Serializable;

public class Movie implements Serializable {

  private String title;
  private int releaseDate;
  private String uniqueID;
  private int score;
  private boolean haveMovie;

  IDManager idManager = IDManager.load(); //Responsible for creating, loading, and serializing unique IDs for each movie object.

  //Constructors: Instantiates the movie objects when called in the main class

  public Movie(String title, int releaseDate, int score) {
    this.title = title;
    this.releaseDate = releaseDate;
    this.uniqueID = idManager.getNextID();
    this.score = score;
    this.haveMovie = true;
  }

  public Movie(String title, int releaseDate, int score, boolean haveMovie) {
    this.title = title;
    this.releaseDate = releaseDate;
    this.uniqueID = idManager.getNextID();
    this.score = score;
    this.haveMovie = haveMovie;
  }

  //Help retrieve the respective values of said movie objects.

  public String getTitle() {
    return title;
  }

  public int getReleaseDate() {
    return releaseDate;
  }

  public int getScore() {
    return score;
  }

  public boolean getHaveMovie() {
    return haveMovie;
  }

  public String getUniqueID() {
    return uniqueID;
  }

  //Help set and/or change the respective values of said objects.

  public void setTitle(String title) {
    this.title = title;
  }

  public void setReleaseDate(int releaseDate) {
    this.releaseDate = releaseDate;
  }

  public void setHaveMovie(boolean haveMovie) {
    this.haveMovie = haveMovie;
  }
}
