
# Playlist Manager

## 1. Project Description

Playlist Manager is a Java application that allows users to create and manage music playlists. Each song contains information about its title, artist, duration, play count, and likes. Users can add, remove, move, and play songs in playlists. The application also demonstrates object-oriented programming concepts such as encapsulation, composition, and object sharing.

## 2. Project Structure

```text
assignment2-playlist/
├── src/
│   ├── Artist.java
│   ├── Song.java
│   ├── Playlist.java
│   ├── Main.java
│   └── LabTests.java
├── docs/
│   ├── classes.png
│   └── screenshots/
├── out/
├── .gitignore
└── README.md
```

## 3. How to Compile and Run

Requirements: Java 17 or newer.

Compile:

```bash
javac -d out src/*.java
```

Run the application:

```bash
java -cp out Main
```

Run tests:

```bash
java -cp out LabTests
```

## 4. Important OOP Concepts

### Why does getArtist() return the original object?

The `getArtist()` method returns the original Artist object because songs share references to Artist objects. This avoids creating unnecessary copies.

### Why does getSongs() return a new array?

The `getSongs()` method creates a new array to protect the internal playlist structure. If a user changes the returned array, the original playlist array remains unchanged. However, the Song objects inside are still shared references.

### Playlist-Song Relationship

A Playlist stores references to Song objects in an internal array. This is aggregation because songs can exist independently of playlists and can be shared between multiple playlists.

An earlier implementation could accidentally allow the same Song object to be added twice. This was fixed by checking object identity with `==` before adding a song.

## 5. UML Class Diagram

![UML Class Diagram](docs/classes.png)

## 6. Screenshots

### Main Application

![Main Output](docs/screenshots/main.png)

### Lab Tests

![Lab Tests Output](docs/screenshots/tests.png)

## 7. AI Disclosure

AI tools were used to assist with understanding requirements, debugging, and reviewing parts of the implementation. The project was tested and reviewed by the student.
