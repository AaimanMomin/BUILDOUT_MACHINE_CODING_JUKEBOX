package com.example.demo.commands;

import java.util.List;
import java.util.stream.Collectors;
import com.example.demo.entities.Song;
import com.example.demo.services.SongService;

public class ListSongsCommand implements ICommand{
    private final SongService songService;
    public ListSongsCommand(SongService songService) { this.songService = songService; }


    @Override
    public void invoke(List<String> tokens) {
        List<Song> all = songService.listSongs();
        for (Song s : all) System.out.println(s);
        String joined = all.stream().map(Song::toString).collect(Collectors.joining(", "));
        System.out.println("[" + joined + "]");
    }
}
