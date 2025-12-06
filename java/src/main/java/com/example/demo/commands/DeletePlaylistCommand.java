package com.example.demo.commands;

import java.util.List;
import com.example.demo.services.PlayerService;
import com.example.demo.services.PlaylistService;

public class DeletePlaylistCommand implements ICommand {

    private final PlaylistService playlistService;
    private final PlayerService  playerService;
    
    public DeletePlaylistCommand(PlaylistService playlistService, PlayerService playerService) {
        this.playlistService = playlistService;
        this.playerService = playerService;
    }

    @Override
    public void invoke(List<String> tokens) {
        // TODO Auto-generated method stub
        if (tokens.size() != 2) throw new RuntimeException("DELETE_PLAYLIST expects playlistName");
        String pname = tokens.get(1);
        playlistService.delete(pname);
        playerService.unloadIfMatches(pname);
        System.out.println("Playlist " + pname + " is deleted!");
        
    }

    
    
}
