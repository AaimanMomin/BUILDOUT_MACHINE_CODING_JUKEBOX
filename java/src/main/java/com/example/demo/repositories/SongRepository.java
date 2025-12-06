package com.example.demo.repositories;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import com.example.demo.entities.Song;

public class SongRepository implements ISongRepository {

    private final Map<Long, Song> map = new HashMap<>();
    private long auto = 1L;
    
    @Override
    public Song save(Song song) {
        // TODO Auto-generated method stub
        Song s = new Song(auto, song.getName(), song.getArtist(), song.getAlbum(), song.getGenre());
        map.put(auto, s);
        auto++;
        return s;
    }

    @Override
    public Optional<Song> findById(Long id) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(map.get(id));
    }

    @Override
    public List<Song> findAll() {
        // TODO Auto-generated method stub
        List<Long> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);
        List<Song> out = new ArrayList<>();
        for(Long k : keys) out.add(map.get(k));
        return out;
    }
    
    
}
