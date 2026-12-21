
public class LabTests {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        Artist artist = new Artist("The Weeknd", "pop", 2011);
        Artist unknownArtist = new Artist("", "", -1);

        Song song = new Song("Blinding Lights", artist, 200);
        Song invalidSong = new Song("", null, -5);

        Playlist playlist = new Playlist("Test Playlist", 3);

        // Normal tests
        check("Artist name", artist.getName().equals("The Weeknd"));
        check("Song title", song.getTitle().equals("Blinding Lights"));
        check("Playlist add", playlist.add(song));

        // Boundary tests
        check("Song duration boundary", new Song("Test", artist, 3600).getSeconds() == 3600);
        check("Playlist capacity boundary", new Playlist("Big", 150).getCapacity() == 100);
        check("Empty playlist mostPlayed", new Playlist("Empty", 5).mostPlayed() == null);

        // Invalid tests
        check("Unknown artist name", unknownArtist.getName().equals("Unknown artist"));
        check("Invalid song title", invalidSong.getTitle().equals("Untitled"));
        check("Invalid song duration", invalidSong.getSeconds() == 0);

        // Play and like tests
        song.play();
        check("Play count", song.getPlays() == 1);
        check("Like works", song.like());
        check("Cannot like more than plays", !song.like());

        // Playlist tests
        check("Cannot add same object twice", !playlist.add(song));
        check("Invalid index returns null", playlist.get(10) == null);

        // getSongs copy test
        Song[] copy = playlist.getSongs();
        copy[0] = null;
        check("getSongs returns separate array", playlist.get(0) == song);

        // Remove test
        check("Remove song", playlist.remove(0) == song);
        check("Playlist becomes empty", playlist.getCount() == 0);

        System.out.println("\n======================");
        System.out.println("PASSED: " + passed);
        System.out.println("FAILED: " + failed);
        System.out.println("======================");
    }

    private static void check(String testName, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + testName);
        } else {
            failed++;
            System.out.println("[FAIL] " + testName);
        }
    }
}
