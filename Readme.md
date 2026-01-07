# HashMap Implementation

## 1. Project Description
This project enables the user to manually create and manipulate a HashMap.

## 2. Tech Stack / Language
- Language: Java 
- IDE: Visual Studio Code

## 3. File Structure
- HashMap.java
- Node.java
- README.md

## 4. Features
- hash(int key): Hashes to get the needed index for the key.
- put(int key, int val): Puts the correct value needed in the hashmap. Deals with collision using linked lists.
- get(int key): Gets the wanted node from the hashmap using the key. 
- remove(int key): Removes the wanted node from the hashmap. 

## 5. Time Complexity
- hash(int key): Average: O(1), Worst: O(1)
- put(int key, int val): Average: O(1), Worst: O(n) 
- get(int key): Average: O(1), Worst: O(n) 
- remove(int key):Average: O(1), Worst: O(n)