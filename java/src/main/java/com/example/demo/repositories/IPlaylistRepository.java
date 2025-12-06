package com.example.demo.repositories;

import java.util.Optional;
import com.example.demo.entities.PlayList;

public interface IPlaylistRepository {
    PlayList save(PlayList playList);
    Optional<PlayList> findByName(String name);
    void deleteByName(String name);
}
