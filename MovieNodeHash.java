/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: MovieNodeHash
    Date: 12/16/2025
    Description: This program helps extend a next pointer to the movie objects so that they can be stored in our database in the form of a hash function (utilizing separate chaining). We decided to include the left and right pointers for each movie node in separate classes, seeing as not every movie object needs a left and right pointer. For example, movies that are being stored in a customer's wishlist do not need a next pointer, seeing as such wishlists are stored in the form of an array. This class ensures that such pointers are only added to each movie object when necessary (like in the hash, for example).
*/

import java.io.*;

public class MovieNodeHash implements Serializable {

  private Movie movie;
  private MovieNodeHash next;

  public MovieNodeHash(Movie movie) {
    this.movie = movie;
  }

  public Movie getMovie() {
    return movie;
  }

  public void setMovie(Movie movie) {
    this.movie = movie;
  }

  public MovieNodeHash getNext() {
    return next;
  }

  public void setNext(MovieNodeHash next) {
    this.next = next;
  }
}
