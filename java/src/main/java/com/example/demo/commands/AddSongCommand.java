package com.example.demo.commands;

import java.util.List;
import com.example.demo.entities.Song;
import com.example.demo.services.SongService;

public class AddSongCommand implements ICommand{
    private final SongService songService;
    public AddSongCommand(SongService songService) { this.songService = songService; }


    @Override
    public void invoke(List<String> tokens) {
        // tokens: ADD_SONG Song_1 Artist_1 Album_1 Genre_1
        if (tokens.size() < 5) throw new RuntimeException("ADD_SONG expects 4 params");
        String name = tokens.get(1);
        String artist = tokens.get(2);
        String album = tokens.get(3);
        String genre = tokens.get(4);
        Song s = songService.addSongs(name, artist, album, genre);
        System.out.println(s);
    }
}
