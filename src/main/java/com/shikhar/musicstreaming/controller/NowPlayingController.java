package com.shikhar.musicstreaming.controller;


import com.shikhar.musicstreaming.entity.NowPlayingEntity;
import com.shikhar.musicstreaming.enums.SongStatus;
import com.shikhar.musicstreaming.service.NowPlaying;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/nowplaying")
@Slf4j
public class NowPlayingController {

    @Autowired
    private NowPlaying nowPlaying;

    @GetMapping("/update")
    public ResponseEntity<NowPlayingEntity> updateStatusSong(@RequestParam Long userId, @RequestParam Long songId, @RequestParam SongStatus status) {
        log.info("Update Song Status : user : {} , songID : {} , status : {}", userId, songId, status);
        return ResponseEntity.ok(nowPlaying.changeState(userId, songId, status));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<NowPlayingEntity> currentPlayingForUser(@PathVariable Long userId) {
        log.info("Fetching current playing for : {}", userId);
        return ResponseEntity.ok(nowPlaying.currentPlaying(userId).get());
    }
}
