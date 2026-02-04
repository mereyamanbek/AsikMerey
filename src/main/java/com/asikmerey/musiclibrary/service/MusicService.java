package com.asikmerey.musiclibrary.service;

import com.asikmerey.musiclibrary.model.Song;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class MusicService {

    private final List<Song> songs = new ArrayList<>();

    public MusicService() {
        songs.add(new Song(1, "Bohemian Rhapsody", "Queen", "Rock", 354));
        songs.add(new Song(2, "Billie Jean", "Michael Jackson", "Pop", 293));
        songs.add(new Song(3, "Lose Yourself", "Eminem", "Hip-Hop", 326));
    }

    public List<Song> getAllSongs() {
        return songs;
    }

    public Optional<Song> getSongById(int id) {
        return songs.stream()
                .filter(song -> song.getId() == id)
                .findFirst();
    }

    public List<Song> getSongsByArtist(String artist) {
        return songs.stream()
                .filter(song -> song.getArtist().equalsIgnoreCase(artist))
                .toList();
    }

    public Song addSong(Song song) {
        songs.add(song);
        return song;
    }
}