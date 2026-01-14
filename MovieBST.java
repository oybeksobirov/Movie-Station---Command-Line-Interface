/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: MovieBST
    Date: 12/16/2025
    Description: This program creates and handles the various functions of a Binary Search Tree, specifically in regards to Movie objects. A binary search tree is a data structure in which each node has up to two pointers that can point to other nodes as opposed to just one, creating a tree-like structure when drawn visually. Movie objects are inserted based on the value of their release date in comparison to the other nodes in the tree at that time. For example, a movie with a release date of 20210324 (March 24th, 2021) would become the left child of the parent with a release date of 20220112 (January 12th, 2022), given that the newer movie is already present and inserted in the binary search tree.
*/

import java.io.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MovieBST implements Serializable {

  private MovieNodeBST root; //Top node of BST

  //Constructor: Creates an empty BST.
  public MovieBST() {
    root = null;
  }

  //Check if the BST contains any elements.
  public boolean isEmptyTree() {
    return root == null;
  }

  //Checks if a node is present in the BST.
  public Movie search(int releaseDate) {
    return searchr(root, releaseDate);
  }

  //Recursive function for searching the BST.
  private Movie searchr(MovieNodeBST root, int releaseDate) {
    if (root == null) return null;
    int nodeReleaseDate = root.getMovie().getReleaseDate();
    if (releaseDate == nodeReleaseDate) {
      return root.getMovie();
    } else if (releaseDate < nodeReleaseDate) {
      return searchr(root.getLeft(), releaseDate);
    } else {
      return searchr(root.getRight(), releaseDate);
    }
  }

  //Inserts a node into the BST.
  public void insert(Movie movie) {
    root = insert2(root, movie);
    save();
  }

  //Recursive function for inserting a node in the BST.
  private MovieNodeBST insert2(MovieNodeBST current, Movie movie) {
    if (current == null) {
      return new MovieNodeBST(movie);
    }

    if (movie.getReleaseDate() < current.getMovie().getReleaseDate()) {
      current.setLeft(insert2(current.getLeft(), movie));
    } else {
      current.setRight(insert2(current.getRight(), movie));
    }

    return current;
  }

  //Prints every node present in the BST from least to greatest.
  public void traverse() {
    traverser(root);
  }

  //Recursive function for traversing the BST (as described above).
  private void traverser(MovieNodeBST node) {
    if (isEmptyTree()) {
      System.out.println("Movie List is Empty");
    } else {
      if (node != null) {
        traverser(node.getLeft());
        System.out.println(
          "Movie Title: " +
          node.getMovie().getTitle() +
          ", Released on: " +
          node.getMovie().getReleaseDate() +
          ", Movie's Score: " +
          node.getMovie().getScore() +
          ", Available? : " +
          node.getMovie().getHaveMovie() +
          ", Movie ID: " +
          node.getMovie().getUniqueID()
        );
        traverser(node.getRight());
      }
    }
  }

  //Prints all nodes and connections present in the BST.
  public void printTree() {
    System.out.println();
    printTree2(root);
    System.out.println();
  }

  //Recursive function for printing the nodes and connections in the BST.
  private void printTree2(MovieNodeBST tree) {
    if (tree != null) {
      System.out.print(tree.getMovie().getReleaseDate() + " ");

      if (tree.getLeft() != null) System.out.print(
        "Left: " + tree.getLeft().getMovie().getReleaseDate() + " "
      );
      else System.out.print("Left: null ");
      if (tree.getRight() != null) System.out.println(
        "Right: " + tree.getRight().getMovie().getReleaseDate() + " "
      );
      else System.out.println("Right: null ");

      printTree2(tree.getLeft());
      printTree2(tree.getRight());
    }
  }

  //Deletes a specified node in the BST, if present.
  public void delete(int rlsd) {
    root = deleteRec(root, rlsd);
  }

  private MovieNodeBST deleteRec(MovieNodeBST root, int rlsd) {
    if (root == null) {
      return root; // Key not found
    }

    // Traverse to find the node
    if (rlsd < root.getMovie().getReleaseDate()) {
      root.setLeft(deleteRec(root.getLeft(), rlsd));
    } else if (rlsd > root.getMovie().getReleaseDate()) {
      root.setRight(deleteRec(root.getRight(), rlsd));
    } else {
      // Case 1 & 2: Node with zero or one child
      if (root.getLeft() == null) {
        return root.getRight();
      } else if (root.getRight() == null) {
        return root.getLeft();
      } else {
        // Case 3: Node with two children
        // Find the in-order successor (smallest in the right subtree)
        int successorKey = minValue(root.getRight());
        root.getMovie().setReleaseDate(successorKey);
        root.setRight(deleteRec(root.getRight(), successorKey));
      }
    }
    return root;
  }

  private int minValue(MovieNodeBST root) {
    int minv = root.getMovie().getReleaseDate(); // Use getKey()
    while (root.getLeft() != null) {
      minv = root.getLeft().getMovie().getReleaseDate(); // Use getKey()
      root = root.getLeft();
    }
    return minv;
  }

  private MovieNodeBST getSuccessor(MovieNodeBST node) {
    while (node.getLeft() != null) node = node.getLeft();
    return node;
  }

  public void save() {
    try (
      ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream("movieBSTTest.ser")
      )
    ) {
      out.writeObject(this);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static MovieBST load() {
    try (
      ObjectInputStream in = new ObjectInputStream(
        new FileInputStream("movieBSTTest.ser")
      )
    ) {
      return (MovieBST) in.readObject();
    } catch (Exception e) {
      return new MovieBST();
    }
  }
}
