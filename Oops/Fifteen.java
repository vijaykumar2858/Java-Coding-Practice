// 15. Write a Java program to create a class called "MusicLibrary" with a collection of songs and methods to add and remove songs, and to play a random song.

import java.util.ArrayList;
import java.util.Random;

class MusicLibrary {
       private ArrayList<Song> songs;

       public MusicLibrary() {
              this.songs = new ArrayList<>();
       }

       public ArrayList<Song> getSongs() {
              return songs;
       }

       public void addSong(Song song) {
              songs.add(song);
       }

       public void removeSong(Song song) {
              songs.remove(song);
       }

       public void playRandomSong() {

              // To prevent from error beacause if we call playRandomSong when it have no songs it throw error 
              if (songs.isEmpty()) {
                     System.out.println("No songs in the library!");
                     return;
              }

              // Create a Random object
              Random random = new Random();

              // Generate a random index within the bounds(Range) of the ArrayList size
              int randomIndex = random.nextInt(songs.size());

              // Get the string at the random index
              Song randomString = songs.get(randomIndex);

              System.out.println("The Random Song: " + randomString);
       }
}

class Song {
       private String title;
       private String artist;

       public Song(String title, String artist) {
              this.title = title;
              this.artist = artist;
       }

       public String getTitle() {
              return title;
       }

       public void setTitle(String title) {
              this.title = title;
       }

       public String getArtist() {
              return artist;
       }

       public void setArtist(String artist) {
              this.artist = artist;
       }

       // we added this because now it prints objects(song1) data (e.g Saiyaara by arijit singh) instead of object address (e.g. Song@5acf9800) --> it is memory address of object
       @Override
       public String toString() {
              return title + " by " + artist;
       }

}

public class Fifteen {
       public static void main(String[] args) {
              MusicLibrary music = new MusicLibrary();
              Song song1 = new Song("Saiyaara", "Arijit Singh");
              Song song2 = new Song("Ae dil hai muskil", "Arijit Singh");
              Song song3 = new Song("Tum hi ho", "Arijit Singh");
              Song song4 = new Song("Aise Deewangi", "Kumar Sanu");
              Song song5 = new Song("Qatal", "Guru Randhawa");

              music.addSong(song2);
              music.addSong(song1);
              music.addSong(song3);
              music.addSong(song4);
              music.addSong(song5);
              System.out.println("Songs in playlist: " + music.getSongs());
              music.playRandomSong();
       }
}
