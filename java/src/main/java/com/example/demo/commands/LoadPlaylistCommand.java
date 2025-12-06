package com.example.demo.commands;

import java.util.List;
import com.example.demo.entities.PlayList;
import com.example.demo.services.PlayerService;
import com.example.demo.services.PlaylistService;

public class LoadPlaylistCommand implements ICommand {

    private final PlaylistService playlistService;
    private final PlayerService playerService;
    public LoadPlaylistCommand(PlaylistService playlistService, PlayerService playerService) { this.playlistService = playlistService; this.playerService = playerService; }
    
    
    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() != 2)
        throw new RuntimeException("LOAD_PLAYLIST expects playlistName");

        String playlistName = tokens.get(1);
        PlayList playlist = playlistService.getByName(playlistName);

        if (playlist == null) {
            System.out.println("Playlist " + playlistName + " does not exist");
            return;
        }

        playerService.loadPlaylist(playlist);

        // EXACT expected output
        System.out.println("Playlist " + playlistName + " loaded");
    }
    
}
