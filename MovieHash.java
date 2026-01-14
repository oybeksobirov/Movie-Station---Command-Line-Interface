/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: MovieHash
    Date: 12/16/2025
    Description: This program uses an array to store a hash data structure, complete with a hash function and separate chaining. For this specific program, if a free spot isn't found through the single hash formula, separate chaining is performed, meaning that a pointer located at the index in the hash table points to the newly-inserted element. Any subsequent collisions in the same spot would be added at the beginning of this linked-list-like structure that forms as a result of collisions. It should also be mentioned that in order for this hash function to work, the length of the array must be a prime number (503 in this program) to prevent the hash functions from looping through the same (possibly filled up) spots in the array. The hash function is also reasonably large to handle 
*/

import java.io.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MovieHash implements Serializable {

  private int n; //Number of nodes in hash
  private MovieNodeHash[] hash; //Declare array of MovieNodeHashs for hash.
  private int hashLength = 503; //Large enough to handle and search for all movies ever created without too much overlap

  //Constructor: Instantiates the hash arrays when declared in the test class.
  public MovieHash() {
    hash = new MovieNodeHash[hashLength];
    n = 0;
  }

  //Checks if the hash is empty.
  public boolean isEmptyHash() {
    return n == 0;
  }

  public void insert(Movie movie) {
    MovieNodeHash node = new MovieNodeHash(movie);
    insert(node);
  }

  //Inserts a node into the array. Initially uses a single hash formula to store node within the bounds of the array. If collision is present, use separate chaining.
  public void insert(MovieNodeHash node) {
    int hash1 = Integer.parseInt(node.getMovie().getUniqueID()) % hashLength; //Single hash formula
    if (hash[hash1] == null) {
      hash[hash1] = node;
      n = n + 1;
    } else {
      MovieNodeHash temp = hash[hash1].getNext();
      hash[hash1].setNext(node);
      node.setNext(temp);
      n = n + 1;
    }
    save();
  }

  //Searches for a specified node in the hash.
  public MovieNodeHash lookUp(int key) {
    int hash1 = key % hashLength;
    if (hash[hash1] != null) {
      if (Integer.parseInt(hash[hash1].getMovie().getUniqueID()) == key) {
        System.out.println(
          "Movie Title: " +
          hash[hash1].getMovie().getTitle() +
          ", Available: " +
          hash[hash1].getMovie().getHaveMovie()
        );
        return hash[hash1];
      } else if (hash[hash1].getNext() != null) {
        MovieNodeHash temp = hash[hash1];
        while (Integer.parseInt(temp.getMovie().getUniqueID()) != key) {
          temp = temp.getNext();
          if (Integer.parseInt(temp.getMovie().getUniqueID()) == key) {
            System.out.println(hash[hash1].getMovie().getTitle());
            return temp;
          }
        }
      }
    }
    return null;
  }

  //Prints all the elements in the hash array.
  public void printHash() {
    for (int i = 0; i < hash.length; i++) {
      if (hash[i] == null) {
        System.out.println("null ");
      } else if (hash[i] != null) {
        if (hash[i].getNext() == null) {
          System.out.println(hash[i].getMovie().getUniqueID());
        } else {
          System.out.print(hash[i].getMovie().getUniqueID() + " ");
          MovieNodeHash temp = hash[i].getNext();
          while (temp != null) {
            System.out.print(temp.getMovie().getUniqueID() + " ");
            temp = temp.getNext();
          }
          System.out.println();
        }
      }
    }
    System.out.println();
  }

  public void save() {
    try (
      ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream("movieHashTest.ser")
      )
    ) {
      out.writeObject(this);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static MovieHash load() {
    try (
      ObjectInputStream in = new ObjectInputStream(
        new FileInputStream("movieHashTest.ser")
      )
    ) {
      return (MovieHash) in.readObject();
    } catch (Exception e) {
      return new MovieHash();
    }
  }
}
