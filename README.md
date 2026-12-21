# Playlist Manager

## Project Description

Playlist Manager is a Java application for creating and managing music playlists. It demonstrates encapsulation, aggregation, and object sharing. Users can add, remove, and rearrange songs in playlists. The application tracks play counts, likes, and total playlist duration. It also includes tests for normal, boundary, and invalid inputs.

## Project Structure

- src/Artist.java
- src/Song.java
- src/Playlist.java
- src/Main.java
- src/LabTests.java
- docs/classes.png
- docs/screenshots/main.png
- docs/screenshots/tests.png

## Compile and Run

Java 17 or newer.

Compile:
    javac -d out src/*.java

Run:
    java -cp out Main

Run tests:
    java -cp out LabTests

## OOP Concepts

### getArtist()

Returns the original Artist object so multiple songs can share the same artist.

### getSongs()

Returns a new array containing references to the original Song objects. Changes to the returned array do not affect the playlist's internal array.

### Playlist-Song Relationship

Playlist stores references to Song objects. This is aggregation because songs can exist independently and can be shared between playlists. The add() method prevents adding the same object twice using ==.

## UML Class Diagram

![UML Class Diagram](docs/classes.png)

## Program Output

### Main
![Main output](docs/screenshots/main.png)

### Tests
![Test results](docs/screenshots/tests.png)

## AI Disclosure

AI tools were used to assist with understanding requirements, debugging, and reviewing the implementation. The student reviewed and tested the code.
