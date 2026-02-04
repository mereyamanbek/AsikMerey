package com.asikmerey.musiclibrary.controller;

import com.asikmerey.musiclibrary.model.Song;
import com.asikmerey.musiclibrary.service.MusicService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/music")
public class MusicController {

    private final MusicService musicService;

    public MusicController(MusicService musicService) {
        this.musicService = musicService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to AsikMerey Music Library!";
    }

    @GetMapping("/songs")
    public List<Song> getAllSongs() {
        return musicService.getAllSongs();
    }

    @GetMapping("/songs/{id}")
    public Song getSongById(@PathVariable int id) {
        return musicService.getSongById(id)
                .orElseThrow(() -> new RuntimeException("Song not found"));
    }

    @GetMapping("/songs/search")
    public List<Song> getSongsByArtist(@RequestParam String artist) {
        return musicService.getSongsByArtist(artist);
    }

    @PostMapping("/songs")
    public Song addSong(@RequestBody Song song) {
        return musicService.addSong(song);
    }
}