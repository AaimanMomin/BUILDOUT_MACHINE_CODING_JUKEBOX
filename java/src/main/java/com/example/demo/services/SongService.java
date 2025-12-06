package com.example.demo.services;

import java.util.List;
import javax.management.RuntimeErrorException;
import com.example.demo.entities.Song;
import com.example.demo.repositories.ISongRepository;

public class SongService {
    private final ISongRepository songRepository;

    public SongService(ISongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public Song addSongs(String name, String artist, String album, String genre){
        Song s = new Song(null, name, artist, album, genre);
        return songRepository.save(s);
    }

    public List<Song> listSongs(){
        return songRepository.findAll();
    }

    public Song getById(Long id){
        return songRepository.findById(id).orElseThrow(() -> new RuntimeException("Song not found: " + id));
    }
}
