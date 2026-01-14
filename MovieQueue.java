/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: MovieQueue
    Date: 12/16/2025
    Description: This program creates a Queue data structure using an array. By using an array, there's a pre-defined limit to the number of elements that can be stored in said queue. Queues have a FIFO (First-In First-Out) property. More specifically, movie objects are added and removed at the beginning of the queue.
    Also, it is possible for the queue to "wrap around" the array. For example, one element of the queue can be at index 99 with the next subsequent element being at index 0, and so forth, so long as the queue itself doesn't exceed the total length of the array itself. The functions related to the queue data structure account for this as well.

*/
import java.io.Serializable;

public class MovieQueue implements Serializable {

  private int n; //Length of queue + first free spot
  private Movie[] data; //Define array so we can use it to represent a queue
  private int front; //Very first element in queue

  //Constructor: Creates an empty queue.
  public MovieQueue() {
    data = new Movie[20];
    front = 0;
    n = 0;
  }

  //Checks if the queue contains any elements.
  public boolean isEmpty() {
    return n == 0;
  }

  //Returns the first/front element of the queue.
  public Movie front() {
    if (n == 0) {
      return null;
    } else {
      return data[front];
    }
  }

  //Returns the length of the queue or the number of elements that aren't null.
  public int length() {
    return n;
  }

  //Returns and subsequently removes the frontmost element in the queue.
  public void dequeue() {
    if (n == 0) {} else {
      Movie temp = data[front];
      front = (front + 1) % 20;
      n = n - 1;
    }
  }

  //Adds an element to the next free spot at the very end of the queue.
  public void enqueue(Movie movie) {
    if (n >= 20) {} else {
      int end = (front + n) % 20;
      data[end] = movie;
      n = n + 1;
    }
  }

  // printQueue method for QueueA
  public void printQueue() {
    if (isEmpty()) {
      System.out.println("Empty WishList");
    } else {
      int tail = (front + n) % 20;
      System.out.println(front);
      System.out.println(tail);
      if (front <= tail) for (int i = front; i < tail; i++) System.out.println(
        data[i].getTitle() +
        ", " +
        data[i].getReleaseDate() +
        ", " +
        data[i].getUniqueID() +
        ", " +
        data[i].getScore() +
        ", " +
        data[i].getHaveMovie()
      );
      else {
        for (int i = front; i < 20; i++) System.out.println(
          data[i].getTitle() +
          ", " +
          data[i].getReleaseDate() +
          ", " +
          data[i].getUniqueID() +
          ", " +
          data[i].getScore() +
          ", " +
          data[i].getHaveMovie()
        );
        for (int i = 0; i < tail; i++) System.out.println(
          data[i].getTitle() +
          ", " +
          data[i].getReleaseDate() +
          ", " +
          data[i].getUniqueID() +
          ", " +
          data[i].getScore() +
          ", " +
          data[i].getHaveMovie()
        );
      }
    }
  }
}
