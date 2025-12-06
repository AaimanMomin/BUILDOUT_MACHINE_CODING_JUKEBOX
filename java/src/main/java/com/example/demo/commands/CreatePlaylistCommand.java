package com.example.demo.commands;

import java.util.List;
import java.util.stream.Collectors;
import com.example.demo.entities.PlayList;
import com.example.demo.services.PlaylistService;

public class CreatePlaylistCommand implements ICommand{
    private final PlaylistService playlistService;
    public CreatePlaylistCommand(PlaylistService playlistService) { this.playlistService = playlistService; }


    @Override
    public void invoke(List<String> tokens) {
        if (tokens.size() < 3) throw new RuntimeException("CREATE_PLAYLIST expects name and song ids");
        String name = tokens.get(1);
        List<Long> ids = tokens.subList(2, tokens.size()).stream().map(Long::parseLong).collect(Collectors.toList());
        PlayList p = playlistService.createPlayList(name, ids);
        System.out.println(p);
    }
}
