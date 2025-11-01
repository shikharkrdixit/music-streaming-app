package com.shikhar.musicstreaming.controller;


import com.shikhar.musicstreaming.entity.Songs;
import com.shikhar.musicstreaming.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/songs")
public class SongsController {

    @Autowired
    private SongService songService;

    @PostMapping("/add/new")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Songs> addSong(@RequestBody Songs song) {
        return ResponseEntity.ok(songService.addSong(song));
    }

    @GetMapping("/fetch/songs")
    public ResponseEntity<List<Songs>> fetchSongs(@RequestParam(required = false) String title, @RequestParam(required = false) String genre,
                                  @RequestParam(required = false) String artist) {
        return ResponseEntity.ok(songService.searchForaSong(title, artist, genre));
    }
}
