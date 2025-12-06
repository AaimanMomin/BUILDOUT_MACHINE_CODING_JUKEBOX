package com.example.demo.services;

import com.example.demo.entities.PlayList;
import com.example.demo.entities.Song;

public class PlayerService {
    private PlayList loadedPlaylist = null;
    private int currentIndex = -1;
    private State state = State.STOPPED;


    private enum State { PLAYING, PAUSED, STOPPED }


    public void loadPlaylist(PlayList p) {
        loadedPlaylist = p;
        currentIndex = 0;
        state = State.STOPPED;
    }


    public void unloadIfMatches(String name) {
        if (loadedPlaylist != null && loadedPlaylist.getName().equals(name)) {
            loadedPlaylist = null;
            currentIndex = -1;
            state = State.STOPPED;
        }
    }


    private Song currentSong() {
        if (loadedPlaylist == null) return null;
        if (loadedPlaylist.getSongs().isEmpty()) return null;
        return loadedPlaylist.getSongs().get(currentIndex);
    }


    public void playToggle() {
        Song cur = currentSong();
        if (cur == null) throw new RuntimeException("No song loaded to play.");
        if (state == State.PLAYING) {
            state = State.PAUSED;
            System.out.println(cur + " is paused!");
        } else {
            state = State.PLAYING;
            cur.incrementPlayCount();
            System.out.println(cur + " is playing!");
        }
    }


    public void stop() {
        Song cur = currentSong();
        if (cur == null) throw new RuntimeException("No song loaded to stop.");
        state = State.STOPPED;
        System.out.println(cur + " is stopped!");
    }


    public void next() {
        if (loadedPlaylist == null || loadedPlaylist.getSongs().isEmpty()) throw new RuntimeException("No playlist loaded or playlist empty.");
        currentIndex = (currentIndex + 1) % loadedPlaylist.getSongs().size();
        state = State.PLAYING;
        Song cur = currentSong();
        cur.incrementPlayCount();
        System.out.println(cur + " is playing!");
    }


    public void previous() {
        if (loadedPlaylist == null || loadedPlaylist.getSongs().isEmpty()) throw new RuntimeException("No playlist loaded or playlist empty.");
        currentIndex = (currentIndex - 1 + loadedPlaylist.getSongs().size()) % loadedPlaylist.getSongs().size();
        state = State.PLAYING;
        Song cur = currentSong();
        cur.incrementPlayCount();
        System.out.println(cur + " is playing!");
    }
}
