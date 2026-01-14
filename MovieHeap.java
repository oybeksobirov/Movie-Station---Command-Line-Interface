/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: MovieHeap
    Date: 12/16/2025
    Description: This program creates and handles the various functions of a Heap using an array. A heap is somewhat similar to a binary search tree in terms of its tree-like structure, but is instead sorted with the highest priority (available movie with the LOWEST score) node as the root of the heap. The left or right order doesn't specifically matter for this data structure. However, it is crucial that the children of any specific node are NOT less than its parent. Otherwise, that messes up the priority aspect of the data structure.
*/

import java.io.*;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class MovieHeap implements Serializable {

  private int n; //Length of Heap + First Free Spot
  private Movie[] heap; //Define array so we can use it to represent a heap.

  //Constructor: Creates an empty Heap.
  public MovieHeap() {
    heap = new Movie[256];
    n = 0;
  }

  //Check if the Heap contains any elements.
  public boolean isEmptyHeap() {
    return n == 0;
  }

  //If present, finds the root of the heap and returns the node.
  public Movie findMin() {
    if (n == 0) {
      return null;
    } else {
      return heap[0];
    }
  }

  //Inserts a new node at the end of the heap. This function also checks (and subsequently readjusts) the priority and placement of nodes in the graph as they are inserted, as seen in the bubbleUp method further below.
  public void insert(Movie node) {
    if (n < 256) {
      heap[n] = node;
      bubbleUp(n);
      n = n + 1;
    } else {
      System.out.println("Heap is full. Movie not inserted.");
    }
  }

  //Helps handle insertions and the properties of the heap intact.
  private void bubbleUp(int index) {
    if (index == 0) {
      return;
    }
    int parentIndex = (index - 1) / 2;

    if (heap[parentIndex].getScore() > heap[index].getScore()) {
      swap(parentIndex, index);
      bubbleUp(parentIndex);
    }
  }

  //Deletes the minimum node in the heap. Reorders the heap accordingly.
  public void deleteMin() {
    if (n == 0) {
      return;
    }
    heap[0] = heap[n - 1];
    heap[n - 1] = null;
    n = n - 1;

    bubbleDown(0);
  }

  //Corresponds with the deleteMin function to help keep the properties of the heap intact.
  private void bubbleDown(int index) {
    int left = 2 * index + 1;
    int right = 2 * index + 2;
    int smallest = index;

    if (left < n && heap[left].getScore() < heap[smallest].getScore()) {
      smallest = left;
    }
    if (right < n && heap[right].getScore() < heap[smallest].getScore()) {
      smallest = right;
    }

    if (smallest != index) {
      swap(index, smallest);
      bubbleDown(smallest);
    }
  }

  //Swaps the parent and child nodes using a local temp variable.
  private void swap(int i, int j) {
    Movie temp = heap[i];
    heap[i] = heap[j];
    heap[j] = temp;
  }

  //Prints all nodes and connections present in the Heap.
  public void printTree() {
    System.out.println();
    printTree2();
    System.out.println();
  }

  //Recursive function for printing the nodes and connections in the Heap.
  private void printTree2() {
    for (int i = 0; i < n; i++) {
      if (heap[i] != null) {
        System.out.print(heap[i].getScore() + " ");

        if (heap[i * 2 + 1] != null) System.out.print(
          "Left: " + heap[i * 2 + 1].getScore() + " "
        );
        else System.out.print("Left: null ");
        if (heap[i * 2 + 2] != null) System.out.println(
          "Right: " + heap[i * 2 + 2].getScore() + " "
        );
        else System.out.println("Right: null ");
      }
    }
  }

  public void save() {
    try (
      ObjectOutputStream out = new ObjectOutputStream(
        new FileOutputStream("movieHeapTest.ser")
      )
    ) {
      out.writeObject(this);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  public static MovieHeap load() {
    try (
      ObjectInputStream in = new ObjectInputStream(
        new FileInputStream("movieHeapTest.ser")
      )
    ) {
      return (MovieHeap) in.readObject();
    } catch (Exception e) {
      return new MovieHeap();
    }
  }
}
