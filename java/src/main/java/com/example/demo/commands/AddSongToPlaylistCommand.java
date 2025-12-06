package com.example.demo.commands;

import java.util.List;
import com.example.demo.entities.PlayList;
import com.example.demo.services.PlaylistService;

public class AddSongToPlaylistCommand implements ICommand{
    private final PlaylistService playlistService;
    public AddSongToPlaylistCommand(PlaylistService playlistService) { this.playlistService = playlistService; }


    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() != 3) throw new RuntimeException("ADD_SONG_TO_PLAYLIST expects playlistName and songId");
        String pname = tokens.get(1);
        Long sid = Long.parseLong(tokens.get(2));
        playlistService.addSongToPlaylist(pname, sid);
        PlayList p = playlistService.getByName(pname);
        System.out.println("Playlist " + pname + " is revised with " + p.revisedRepresentation());
    }
}
