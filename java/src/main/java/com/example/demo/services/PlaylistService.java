package com.example.demo.services;

import java.util.List;
import com.example.demo.entities.PlayList;
import com.example.demo.entities.Song;
import com.example.demo.repositories.IPlaylistRepository;

public class PlaylistService {
    private final IPlaylistRepository playlistRepository;
    private final SongService songService;

    public PlaylistService(IPlaylistRepository playlistRepository, SongService songService) {
        this.playlistRepository = playlistRepository;
        this.songService = songService;
    }

    public PlayList createPlayList(String name, List<Long> songIds){
        PlayList p = new PlayList(null, name);
        for(Long id : songIds){
            Song s = songService.getById(id);
            p.addSong(s);
        }
        playlistRepository.save(p);
        return p;
    }

    public PlayList getByName(String name) {
        return playlistRepository.findByName(name).orElseThrow(() -> new RuntimeException("Playlist not found: " + name));
    }
        
        
    public void delete(String name) { playlistRepository.deleteByName(name); }
        
        
    public void addSongToPlaylist(String playlistName, Long songId) {
        PlayList p = getByName(playlistName);
        Song s = songService.getById(songId);
        p.addSong(s);
        playlistRepository.save(p);
    }
        
        
    public void deleteSongFromPlaylist(String playlistName, Long songId) {
        PlayList p = getByName(playlistName);
        p.removeSongById(songId);
        playlistRepository.save(p);
    }
    
}
