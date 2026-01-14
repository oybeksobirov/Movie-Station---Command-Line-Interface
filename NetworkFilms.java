/*
    Name(s): Joseph, Artem, Jonathan, Oybek
    Program Name: NetworkFilms
    Date: 12/16/2025
    Description: This class is the main class of our NetworkFilms database. It handles many different functions that allow administrators to perform actions regarding our movie and customer database as well as customer requests. 
*/

import java.util.*;

public class NetworkFilms {

  private MovieBST allMovies = new MovieBST(); //BST for all available and unremoved unavailable movies
  private MovieHeap availableMovies = new MovieHeap(); //Heap for all available movies
  private CustomerBST customers = new CustomerBST(); //BST to access customer info
  private static MovieHash searchAllMovies = new MovieHash(); //Hash to search all movies by unique ID

  public NetworkFilms() {
    allMovies = MovieBST.load();
    availableMovies = MovieHeap.load();
    customers = CustomerBST.load();
    searchAllMovies = MovieHash.load();
  }

  public void run() {
    Scanner scanner = new Scanner(System.in);
    int response = 0;
    boolean exit = false;

    while (!exit) {
      printMenu();
      try {
        response = scanner.nextInt();
        scanner.nextLine();
      } catch (InputMismatchException e) {
        System.out.println("Please enter a valid number." + e);
        scanner.nextLine();
        continue;
      }
      if (response == 1) {
        createMovie(scanner);
      } else if (response == 2) {
        removeMovie(scanner);
      } else if (response == 3) {
        addCustomer(scanner);
      } else if (response == 4) {
        updateWishlist(scanner);
      } else if (response == 5) {
        searchID(scanner);
      } else if (response == 6) {
        printMoRlsDat(scanner);
      } else if (response == 7) {
        exit = true;
      }
    }
  }

  private void createMovie(Scanner scanner) {
    String title = null;
    boolean error = true;
    int releaseDate = 0;
    int score = 0;

    while (error == true) {
      try {
        System.out.println("Please enter the title of the movie:");
        title = scanner.nextLine();
        error = false;
      } catch (InputMismatchException e) {
        System.out.println("Please enter a valid title.");
        scanner.nextLine();
        error = true;
      }
    }
    error = true;
    while (error == true) {
      try {
        System.out.println(
          "Please enter the release date of the movie (Format YYYYMMDD):"
        );
        releaseDate = scanner.nextInt();
        error = false;
      } catch (InputMismatchException e) {
        System.out.println("Please enter a valid release date.");
        scanner.nextLine();
        error = true;
      }
    }
    error = true;
    while (error == true) {
      try {
        do {
          System.out.println("Please enter the score of the movie (0-100):");
          score = scanner.nextInt();
        } while (score < 0 && score > 100);
        error = false;
      } catch (InputMismatchException e) {
        System.out.println("Please enter a valid score.");
        scanner.nextLine();
        error = true;
      }
    }
    error = true;

    Movie movie = new Movie(title, releaseDate, score);
    System.out.println("Movie added!");
    System.out.println(
      movie.getTitle() +
      ", " +
      movie.getReleaseDate() +
      ", " +
      movie.getUniqueID() +
      ", " +
      movie.getScore() +
      ", " +
      movie.getHaveMovie()
    );

    allMovies.insert(movie);
    allMovies.save();

    searchAllMovies.insert(movie);
    searchAllMovies.save();

    if (movie.getHaveMovie() == true) {
      availableMovies.insert(movie);
      availableMovies.save();
    }
  }

  private void removeMovie(Scanner scanner) {
    String response = "";
    while (true) {
      if (availableMovies.findMin() == null) {
        System.out.println("The list of available movies is empty.");
        break;
      }
      System.out.println(
        "Here is the least popular movie: " +
        availableMovies.findMin().getTitle()
      );

      boolean validResponse = false;

      do {
        System.out.println(
          "Do you want to remove this movie? [Y] for yes or 'exit' to go to the main menu."
        );
        response = scanner.nextLine().toUpperCase();

        if (
          response.equals("Y") ||
          response.equals("N") ||
          response.equalsIgnoreCase("EXIT")
        ) {
          validResponse = true;
        } else {
          System.out.println("Invalid input, please try again");
        }
      } while (!validResponse);
      if (response.equalsIgnoreCase("EXIT")) {
        break;
      } else if (response.equals("Y")) {
        Movie movie = availableMovies.findMin();
        movie.setHaveMovie(false);
        allMovies.search(movie.getReleaseDate()).setHaveMovie(false);
        searchAllMovies
          .lookUp(Integer.parseInt(movie.getUniqueID()))
          .getMovie()
          .setHaveMovie(false);
        availableMovies.deleteMin();
        availableMovies.save();
        allMovies.save();
        searchAllMovies.save();
        System.out.println("Movie removed and changes saved.");
      }
    }
    System.out.println("Going to main menu...");
  }

  // Wrap the main logic in a while loop
  private void addCustomer(Scanner scanner) {
    while (true) {
      System.out.println("\n--- Customer Search Portal ---");
      System.out.print(
        "Enter The Last 4 Numbers of Your credit Card (or type 'exit' to quit): "
      );

      // Check for exit condition
      if (scanner.hasNext("exit")) {
        scanner.nextLine();
        break; // Exit the while loop
      }

      // Input validation for integer key
      if (!scanner.hasNextInt()) {
        System.out.println("Invalid input. Please enter a 4-digit number.");
        scanner.nextLine();
        continue; // Restart the loop iteration
      }

      int key = scanner.nextInt();
      scanner.nextLine();

      Customer sch = customers.search(key);

      if (sch == null) {
        System.out.println(
          "You Either inputed an invalid number or you are not in the system"
        );
        System.out.println(
          "If you would like to add yourself into our system then plese type 'add' or anything else to go back to search"
        );
        String cus_add = scanner.nextLine();
        if (cus_add.equals("add")) {
          System.out.print("Enter Your Name: ");
          String n_add = scanner.nextLine();
          System.out.print("Enter the last 4 numbers of your credit card: ");
          int ccn_add = scanner.nextInt();
          scanner.nextLine();
          System.out.print("Enter Your Email: ");
          String email_add = scanner.nextLine();
          Customer cus = new Customer(n_add, ccn_add, email_add);
          customers.insert(cus);
          customers.save();
        }
      } else {
        System.out.println("Customer Found!");
        System.out.println("Name: " + sch.getName());

        System.out.println(
          "Credit Card Number: " + String.format("%04d", sch.getCardNumber())
        );
        System.out.println("Email: " + sch.getEmailAddress());

        System.out.println(
          "\nTo change Name type:'C_N'. For Credit Card Num: 'C_CCN' For Email: 'C_E'. Type anything else to go back to search."
        );
        String change = scanner.nextLine();
        boolean madeChange = false;

        if (change.equals("C_N")) {
          System.out.print("Enter New Name: ");
          String N_name = scanner.nextLine();
          sch.setName(N_name);
          System.out.println("Customer Name Changed!");
          madeChange = true;
        } else if (change.equals("C_CCN")) {
          System.out.print("Enter New Credit Card Number: ");

          boolean error = true;

          while (error == true) {
            error = false;
            try {
              int N_ccn = scanner.nextInt();
              scanner.nextLine();
              customers.delete(sch);
              sch.setCardNumber(N_ccn);
              customers.insert(sch);
              System.out.println("Customer CCN Changed!");
              madeChange = true;
            } catch (InputMismatchException e) {
              System.out.println("Please enter a valid number." + e);
              scanner.nextLine();
              error = true;
            }
          }
        } else if (change.equals("C_E")) {
          System.out.print("Enter New Email: ");
          String N_email = scanner.nextLine();
          sch.setEmailAddress(N_email);
          System.out.println("Customer Email Changed!");
          madeChange = true;
        } else {
          System.out.println("No changes requested.");
        }

        if (madeChange) {
          customers.save();
          System.out.println("New Customer Info Saved!");
        }
      }
      // Loop automatically returns to the start for a new search/action
    }

    System.out.println("End of program. Goodbye!");
    System.out.println("Going back to the main menu...");
  }

  private void updateWishlist(Scanner scanner) {
    int number = 0;
    String response = "";
    boolean error = true;
    //Confirming customer via card number
    while (true) {
      while (error == true) {
        error = false;
        try {
          System.out.println(
            "Please enter your card number to confirm customer or type '0' to go back to the main menu:"
          );
          number = Integer.parseInt(scanner.nextLine());
        } catch (InputMismatchException e) {
          System.out.println("Please enter a valid credit card number.");
          error = true;
        } catch (NumberFormatException e) {
          System.out.println("Please enter a valid credit card number.");
          error = true;
        }

        if (number == 0) {
          System.out.println("Going back to the main menu...");
          break;
        } else if (customers.search(number) == null) {
          System.out.println("Customer does not exist.");
          error = true;
        }
      }

      if (number == 0) {
        break;
      }

      Customer customer = customers.search(number);

      System.out.println("Hello, " + customer.getName() + "!");

      //Updating Wishlist

      if (customer.getWishlist().front() != null) {
        while (customer.getWishlist().front().getHaveMovie() == false) {
          System.out.println(
            "Movie ID " +
            customer.getWishlist().front().getUniqueID() +
            " is not available anymore. Deleting movie from wishlist..."
          );
          customer.getWishlist().dequeue();
          customers.save();
          if (customer.getWishlist().front() == null) {
            break;
          }
        }
      } else {
        System.out.println("There are no movies in the wishlist.");
      }

      while (
        !(response.equals("exit")) ||
        !(response.equals("A")) ||
        !(response.equals("S"))
      ) {
        System.out.println(
          "Type [S] to see the next movie in the wishlist, type [A] to add a new movie, type 'exit' to go back to the main menu."
        );
        response = scanner.nextLine();

        if (response.equalsIgnoreCase("S")) {
          if (customer.getWishlist().front() != null) {
            System.out.println(
              "The next movie in your wishlist is:" +
              customer.getWishlist().front().getTitle()
            );
            System.out.println(
              "Type [D] to delete the movie. Type anything else to go back."
            );
            response = scanner.nextLine();

            if (response.equalsIgnoreCase("D")) {
              System.out.println("Deleting movie from wishlist...");
              customer.getWishlist().dequeue();
              customers.save();
            } else {
              System.out.println("Movie not deleted.");
            }
          } else {
            System.out.println("There are no movies in the wishlist.");
          }
        } else if (response.equalsIgnoreCase("A")) {
          while (true) {
            try {
              System.out.println(
                "Please enter the unique ID of the movie you want to add (or type '0' to go back):"
              );
              number = Integer.parseInt(scanner.nextLine());
              break;
            } catch (Exception e) {
              System.out.println("Invalid ID.");
            }
          }

          if (searchAllMovies.lookUp(number) != null) {
            Movie movie = searchAllMovies.lookUp(number).getMovie();

            System.out.println("Movie found!");
            System.out.println(movie.getTitle() + ", " + movie.getUniqueID());
            if (
              movie.getHaveMovie() == true &&
              customer.getWishlist().length() < 20
            ) {
              System.out.println("Adding to wishlist...");
              customer.getWishlist().enqueue(movie);
              customers.save();
            } else if (movie.getHaveMovie() == false) {
              System.out.println(
                "Movie is unavailable. Movie not added to wishlist."
              );
            } else if (customer.getWishlist().length() >= 20) {
              System.out.println(
                "Your wishlist is full. Movie not added to wishlist."
              );
            }
          } else if (number == 0) {
            System.out.println("Going back...");
          } else {
            System.out.println("Movie not found.");
          }
        } else if (response.equalsIgnoreCase("exit")) {
          break;
        }
      }
      if (response.equalsIgnoreCase("exit")) {
        break;
      }
    }
  }

  private void printMoRlsDat(Scanner scanner) {
    if (allMovies.isEmptyTree()) {
      allMovies.traverse();
    } else {
      try {
        allMovies.traverse();
        System.out.print(
          "If you want to delete a Movie thats unavailable Enter it's release data (Otherwise type a random string): "
        );
        int mov_del = scanner.nextInt();
        scanner.nextLine();
        if (allMovies.search(mov_del) == null) {} else {
          if (allMovies.search(mov_del).getHaveMovie() == true) {
            System.out.println(
              "This Movie is available so you can't delete it"
            );
          } else {
            allMovies.delete(mov_del);
            allMovies.save();
            System.out.print("Movie Deleted");
          }
        }
      } catch (InputMismatchException e) {
        System.out.println("Please enter a valid number." + e);
        scanner.nextLine();
      }
    }
  }

  private void searchID(Scanner scanner) {
    int finder = 0;
    MovieNodeHash movieSearch = null;

    while (true) {
      while (true) {
        try {
          System.out.print(
            "Enter the ID of the Movie you want to find (or type '0' to go back to the main menu): "
          );
          finder = Integer.parseInt(scanner.nextLine());
          break;
        } catch (Exception e) {
          System.out.println("Please enter a valid movie ID.");
        }
      }

      movieSearch = searchAllMovies.lookUp(finder);

      if (finder == 0) {
        System.out.println("Going back to the main menu...");
        break;
      }

      if (movieSearch == null) {
        System.out.println("Movie not found.");
      }
    }

    if (finder == 0) {} else {
      movieSearch = searchAllMovies.lookUp(finder);
      System.out.println("Movie found!");
      System.out.println(
        movieSearch.getMovie().getTitle() +
        ", " +
        movieSearch.getMovie().getHaveMovie()
      );
    }
  }

  private void printMenu() {
    System.out.println("\n--- Welcome to Parker Films!---");
    System.out.println("1. Add new movie");
    System.out.println("2. Remove Least Popular Movie");
    System.out.println("3. Add Customer");
    System.out.println("4. Update Customer Wishlist");
    System.out.println("5. Search movie by ID");
    System.out.println("6. Print Movies by Release Date");
    System.out.println("7. Exit");
    System.out.println("\n-------------------------------");
  }

  public static void main(String[] args) {
    NetworkFilms o = new NetworkFilms();
    o.run();
    System.out.println("Thank You For using our database!");
    System.out.println("Any Questions?");
  }
}
