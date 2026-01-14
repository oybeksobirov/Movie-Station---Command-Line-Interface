/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: MovieNodeBST
    Date: 12/16/2025
    Description: This program helps extend left and right pointers to the movie objects so that they can be stored in our database in the form of a binary search tree. We decided to include the left and right pointers for each movie node in separate classes, seeing as not every movie object needs a left and right pointer. For example, movies that are being stored in a customer's wishlist do not need left and right pointers. This class ensures that such pointers are only added to each movie object when necessary (like in the binary search tree, for example).
*/

import java.io.*;

public class MovieNodeBST implements Serializable {

  private Movie movie;
  private MovieNodeBST left;
  private MovieNodeBST right;
  private int key;

  public MovieNodeBST(Movie movie) {
    this.movie = movie;
  }

  public Movie getMovie() {
    return movie;
  }

  public void setMovie(Movie movie) {
    this.movie = movie;
  }

  public MovieNodeBST getLeft() {
    return left;
  }

  public void setLeft(MovieNodeBST left) {
    this.left = left;
  }

  public MovieNodeBST getRight() {
    return right;
  }

  public void setRight(MovieNodeBST right) {
    this.right = right;
  }
}
