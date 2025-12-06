package com.example.demo.entities;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PlayList {
    private final Long id;
    private final String name;
    private final List<Song> songs = new ArrayList<>();
    
    public PlayList(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Song> getSongs() {
        return songs;
    }
    
    public void addSong(Song s) { 
        songs.add(s); 
    }

    public void removeSongById(Long id) { 
        songs.removeIf(s -> s.getId().equals(id)); 
    }


    @Override
    public String toString() { 
        return "Playlist [id=" + id + "]"; 
    }


    public String revisedRepresentation() {
        return "[" + songs.stream().map(Song::toString).collect(Collectors.joining(", ")) + "]";
    }
    
}
