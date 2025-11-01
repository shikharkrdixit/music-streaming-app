package com.shikhar.musicstreaming.controller;


import com.shikhar.musicstreaming.entity.Playlist;
import com.shikhar.musicstreaming.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("playlist")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    @PostMapping("/create/new")
    public ResponseEntity<Playlist> createPlaylist(@RequestBody Playlist playlist) {
        return ResponseEntity.ok(playlistService.createPlaylist(playlist));
    }

    @PostMapping("/add/song")
    public ResponseEntity<Playlist> addSongInPlaylist(@RequestParam Long playlistId, @RequestParam Long songId) {
        return ResponseEntity.ok(playlistService.addSongInPlaylist(playlistId, songId));
    }

    @PostMapping("/remove/song")
    public ResponseEntity<Playlist> removeSongFromPlaylist(@RequestParam Long playlistId, @RequestParam Long songId) {
        return ResponseEntity.ok(playlistService.removeSongFromPlaylist(playlistId, songId));
    }

    @GetMapping("/fetch/playlist/{userId}")
    public ResponseEntity<List<Playlist>> fetchUserPlaylist(@PathVariable Long userId){
        return ResponseEntity.ok(playlistService.fetchUserPlaylist(userId));
    }


}
