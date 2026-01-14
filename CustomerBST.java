/*
	Name(s): Joseph, Artem, Oybek, Johnathan
	Program Name: CustomerBST
	Date: 12/16/2025
	Description: This program creates and handles the various functions of a Binary Search Tree, specifically in regards to Customer objects. A binary search tree is a data structure in which each node has up to two pointers that can point to other nodes as opposed to just one, creating a tree-like structure when drawn visually. Customer objects are inserted based on the value of their card number in comparison to the other nodes in the tree at that time. For example, a customer with a card number of '2234' would become the left child of the parent with a card number of '3478', given that the node with card number '3478' is already present and inserted in the binary search tree.
*/

import java.io.*;

public class CustomerBST implements Serializable {

  private Customer root; //Top node of BST

  //Constructor: Creates an empty CustomerBST.
  public CustomerBST() {
    root = null;
  }

  //Check if the BST contains any elements.
  public boolean isEmptyTree() {
    return root == null;
  }

  //Checks if a node is present in the BST.
  public Customer search(int key) {
    return searchr(root, key);
  }

  //Recursive function for searching the BST.
  public Customer searchr(Customer root, int key) {
    if (root == null) {
      return null;
    } else if (key == root.getCardNumber()) {
      return root;
    } else if (key < root.getCardNumber()) {
      return searchr(root.getLeft(), key);
    } else {
      return searchr(root.getRight(), key);
    }
  }

  //Inserts a node into the BST.
  public void insert(Customer node) {
    if (root == null) {
      root = node;
    } else {
      insert2(root, node);
    }
    save();
  }

  //Recursive function for inserting a node in the BST.
  private void insert2(Customer root, Customer node) {
    if (node.getCardNumber() < root.getCardNumber()) {
      if (root.getLeft() == null) {
        root.setLeft(node);
      } else {
        insert2(root.getLeft(), node);
      }
    } else {
      if (root.getRight() == null) {
        root.setRight(node);
      } else {
        insert2(root.getRight(), node);
      }
    }
  }

  //Prints every node present in the BST from least to greatest.
  public void traverse() {
    traverser(root);
  }

  //Recursive function for traversing the BST (as described above).
  private void traverser(Customer node) {
    if (node != null) {
      traverser(node.getLeft());
      System.out.print(node.getCardNumber() + " ");
      traverser(node.getRight());
    }
  }

  //Prints all nodes and connections present in the BST.
  public void printTree() {
    System.out.println();
    printTree2(root);
    System.out.println();
  }

  //Recursive function for printing the nodes and connections in the BST.
  private void printTree2(Customer tree) {
    if (tree != null) {
      System.out.print(tree.getCardNumber() + " ");

      if (tree.getLeft() != null) System.out.print(
        "Left: " + tree.getLeft().getCardNumber() + " "
      );
      else System.out.print("Left: null ");
      if (tree.getRight() != null) System.out.println(
        "Right: " + tree.getRight().getCardNumber() + " "
      );
      else System.out.println("Right: null ");

      printTree2(tree.getLeft());
      printTree2(tree.getRight());
    }
  }

  //Deletes a specified node in the BST, if present.
  public void delete(Customer p) {
    if (root != null) {
      if (p == root) {
        root = deleteRoot(root);
      } else {
        delete2(root, p);
      }
    }
    save();
  }

  //Recursive function for deleting the specified node once found.
  private Customer deleteRoot(Customer t) {
    Customer temp = t;
    if (t.getRight() == null && t.getLeft() == null) {
      return null;
    } else if (t.getLeft() == null) {
      t = t.getRight();
      temp.setRight(null);
      return t;
    } else if (t.getRight() == null) {
      t = t.getLeft();
      temp.setLeft(null);
      return t;
    } else {
      Customer newRoot = getSuccessor(t.getRight());
      delete(newRoot);
      newRoot.setRight(t.getRight());
      newRoot.setLeft(t.getLeft());
      t.setLeft(null);
      t.setLeft(null);
      return newRoot;
    }
  }

  //Recursive function for finding the node that needs to be deleted.
  private void delete2(Customer t, Customer p) {
    if (t.getLeft() != null && p.getCardNumber() < t.getCardNumber()) {
      if (p.getCardNumber() == t.getLeft().getCardNumber()) {
        t.setLeft(deleteRoot(t.getLeft()));
      } else {
        delete2(t.getLeft(), p);
      }
    } else if (t.getRight() != null && p.getCardNumber() > t.getCardNumber()) {
      if (p.getCardNumber() == t.getRight().getCardNumber()) {
        t.setRight(deleteRoot(t.getRight()));
      } else {
        delete2(t.getRight(), p);
      }
    }
  }

  //Recursive function for finding the successor of the deleted node (if it has two children).
  private Customer getSuccessor(Customer t) {
    if (t.getLeft() == null) {
      return t;
    } else {
      return getSuccessor(t.getLeft());
    }
  }

  public void save() {
    try (
      ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream("customerBSTTest.ser")
      )
    ) {
      out.writeObject(this);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static CustomerBST load() {
    try (
      ObjectInputStream in = new ObjectInputStream(
        new FileInputStream("customerBSTTest.ser")
      )
    ) {
      return (CustomerBST) in.readObject();
    } catch (Exception e) {
      return new CustomerBST();
    }
  }
}
