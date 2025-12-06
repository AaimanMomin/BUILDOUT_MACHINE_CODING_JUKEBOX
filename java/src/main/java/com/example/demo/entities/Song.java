package com.example.demo.entities;

public class Song {

    private final Long id;
    private final String name;
    private final String artist;
    private final String album;
    private final String genre;
    private int playCount = 0;
    
    public Song(Long id, String name, String artist, String album, String genre) {
        this.id = id;
        this.name = name;
        this.artist = artist;
        this.album = album;
        this.genre = genre;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getArtist() {
        return artist;
    }

    public String getAlbum() {
        return album;
    }

    public String getGenre() {
        return genre;
    }

    public int getPlayCount() {
        return playCount;
    }

    public void incrementPlayCount(){
        playCount++;
    }

    @Override
    public String toString() {
        return "Song [id=" + id + "]";
    }
}
