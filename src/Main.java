
public class Main {
    public static void main(String[] args) {

        // Artists
        Artist artist1 = new Artist("The Weeknd", "pop", 2011);
        Artist artist2 = new Artist("Linkin Park", "rock", 1996);

        // Songs
        Song song1 = new Song("Blinding Lights", artist1, 200);
        Song song2 = new Song("Numb", artist2, 185);
        Song song3 = new Song("Save Your Tears", artist1, 215);
        Song song4 = new Song("Zhangir's Song", artist2, 240);

        // Invalid objects
        Artist invalidArtist = new Artist("", "", -1);
        Song invalidSong = new Song("", null, -5);

        System.out.println("=== INVALID OBJECTS ===");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        // Playlists
        Playlist playlist1 = new Playlist("My Favorites", 10);
        Playlist playlist2 = new Playlist("Chill Music", 10);

        // Adding songs
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist1.add(song4);

        playlist2.add(song1);
        playlist2.add(song3);

        // Playing playlists
        playlist1.playAll();
        playlist1.playAll();
        playlist1.playAll();

        playlist2.playAll();

        // Likes
        song1.like();
        song1.like();
        song2.like();
        song3.like();

        System.out.println("\n=== PLAYLIST 1 ===");
        playlist1.printReport();

        System.out.println("\n=== PLAYLIST 2 ===");
        playlist2.printReport();

        // Shared object demonstration
        System.out.println("\n=== SHARED SONG ===");
        System.out.println("Song plays in playlist 1: " + playlist1.get(0).getPlays());
        System.out.println("Song plays in playlist 2: " + playlist2.get(0).getPlays());

        // Most played song
        System.out.println("\n=== MOST PLAYED ===");
        System.out.println(playlist1.mostPlayed());

        // Move song
        System.out.println("\n=== MOVE SONG ===");
        playlist1.moveUp(2);
        playlist1.printReport();

        // Remove song
        System.out.println("\n=== REMOVE SONG ===");
        playlist1.remove(1);
        playlist1.printReport();

        // getSongs copy demonstration
        System.out.println("\n=== ARRAY COPY TEST ===");
        Song[] copiedSongs = playlist1.getSongs();

        System.out.println("Original first song: " + playlist1.get(0).getTitle());

        copiedSongs[0] = null;

        System.out.println("Copied array first element: " + copiedSongs[0]);
        System.out.println("Original playlist first song: " + playlist1.get(0).getTitle());
    }
}
