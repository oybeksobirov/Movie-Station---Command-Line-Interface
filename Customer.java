/*
	Name(s): Joseph, Artem, Oybek, Johnathan
	Program Name: Customer
	Date: 12/16/2025
	Description: This program creates a Customer object, which contains the customer's name in the form of a string, an ssn in the form of an integer, and an object named "next", which essentially acts as a connector between different nodes, or a pointer. Using these connectors, it is possible to access the attributes of nodes other than the first one through methods like setNext and getNext. On top of the typical getters and setters for the aforementioned attributes, there's also a method called getKey that returns the last four digits of an ssn. 
*/
import java.io.*;

public class Customer implements Serializable {

  private String name;
  private int cardNumber;
  private String emailAddress;
  private MovieQueue wishlist;
  private Customer left;
  private Customer right;

  //Constructors: Instantiates the Customer objects when called in the main class

  public Customer(String name, int cardNumber, String emailAddress) {
    this.name = name;
    this.cardNumber = cardNumber;
    this.emailAddress = emailAddress;
    this.wishlist = new MovieQueue();
  }

  //Help retrieve and/or change the respective values of said Customer objects and attributes.

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getCardNumber() {
    return cardNumber;
  }

  public void setCardNumber(int cardNumber) {
    this.cardNumber = cardNumber;
  }

  public String getEmailAddress() {
    return emailAddress;
  }

  public void setEmailAddress(String emailAddress) {
    this.emailAddress = emailAddress;
  }

  public MovieQueue getWishlist() {
    return wishlist;
  }

  public void setWishlist(MovieQueue wishlist) {
    this.wishlist = wishlist;
  }

  public Customer getLeft() {
    return left;
  }

  public void setLeft(Customer left) {
    this.left = left;
  }

  public Customer getRight() {
    return right;
  }

  public void setRight(Customer right) {
    this.right = right;
  }
}
