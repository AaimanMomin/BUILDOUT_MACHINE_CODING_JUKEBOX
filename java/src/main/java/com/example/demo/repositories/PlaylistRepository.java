package com.example.demo.repositories;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import com.example.demo.entities.PlayList;

public class PlaylistRepository implements IPlaylistRepository{

    private final Map<String, PlayList> map = new HashMap<>();
    private long auto = 1L;

    @Override
    public PlayList save(PlayList playList) {
        // TODO Auto-generated method stub
        map.put(playList.getName(), playList);
        return playList;
    }

    @Override
    public Optional<PlayList> findByName(String name) {
        // TODO Auto-generated method stub
        return Optional.ofNullable(map.get(name));
    }

    @Override
    public void deleteByName(String name) {
        // TODO Auto-generated method stub
        map.remove(name);
    }
    
}
