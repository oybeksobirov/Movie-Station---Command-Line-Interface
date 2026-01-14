/*
	Name(s): Joseph, Artem, Oybek, Johnathan
	Program Name: IDManager
	Date: 12/16/2025
	Description: This program helps create a unique ID for each individual movie that gets added into our NetworkFilms database. The first movie ever created in the system has a unique ID of 00001, the next movie ever created has a unique ID of 00002, and so forth. These IDs are incredibly useful for sorting, and are used throughout the numerous different data structures to help with identification of each movie. Even if a movie is made unavailable, administrators can still access unavailable movies using their unique ID. This program also utilizes serialization so that the ID does not reset back to 0 when the program is turned off and rebooted. 
*/

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class IDManager implements Serializable {

  private int nextID;

  public IDManager(int startingID) {
    this.nextID = startingID;
  }

  public String getNextID() {
    String id = String.format("%05d", nextID);
    nextID++;
    save(this);
    return id;
  }

  public static void save(IDManager manager) {
    try (
      ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream("movie_count.ser")
      )
    ) {
      out.writeObject(manager);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static IDManager load() {
    try (
      ObjectInputStream in = new ObjectInputStream(
        new FileInputStream("movie_count.ser")
      )
    ) {
      return (IDManager) in.readObject();
    } catch (Exception e) {
      return new IDManager(1);
    }
  }
}
