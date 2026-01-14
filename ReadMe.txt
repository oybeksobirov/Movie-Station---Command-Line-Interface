Movie Station – Data Structures Project

This repository contains a group project completed for COM 212 – Data Structures. The purpose of the project was to design the core data structures behind a movie streaming service called NetworkFilms, with a primary focus on efficiency and correct runtime behavior rather than user interface design.

Project Description

Each customer record stores a name, credit card number, email address, and a wish-list of up to twenty movies. Customers are stored in a Binary Search Tree, keyed by credit card number, allowing customer information to be accessed and modified in average less than O(n) time.

A customer’s wish-list is implemented using an array-backed queue. This allows the next movie to be accessed in constant time, removed in constant time if desired or unavailable, and new movies to be added to the back of the list in constant time.

The movie archive stores the title, release date, unique ID, Rotten Tomatoes popularity score, and availability status for each movie. Movies are primarily stored using node-based structures and organized in Binary Search Trees to support access by both release date and movie ID in less than O(n) time. Printing all movies in order of release date is handled through tree traversal.

To manage available movies, a priority queue (min heap) is used. This allows administrators to view the least-rated available movie in constant time and add or remove movies in less than O(n) time. This mechanism ensures that space is always available for new movies while preserving historical records of unavailable titles.

Notes

This project was developed strictly to meet the performance constraints specified in the assignment. Emphasis was placed on choosing appropriate data structures for each operation and ensuring that all runtime requirements were satisfied.

Course: COM 212 – Data Structures
Project Type: Group Project
Programming Language: Java