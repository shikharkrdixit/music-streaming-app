package com.shikhar.musicstreaming.service.impl;

import com.shikhar.musicstreaming.CustomException.EntityNotFound;
import com.shikhar.musicstreaming.configuration.SongSpecification;
import com.shikhar.musicstreaming.entity.Songs;
import com.shikhar.musicstreaming.repository.SongsRepository;
import com.shikhar.musicstreaming.service.SongService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Slf4j
public class SongServiceImpl implements SongService {

    @Autowired
    private SongsRepository songsRepository;


    @Override
    public Songs addSong(Songs song) {
        log.info("Saving a new song");
        return songsRepository.save(song);
    }

    @Override
    public List<Songs> searchForaSong(String title, String artist, String genre) {
        log.info("Search for song by title : {}, artist : {}, genre : {}", title, artist, genre);
        List<Songs> songs = songsRepository.findAll(SongSpecification.getSongSpecification(title, artist, genre));
        return songs;
    }

    @Override
    public Optional<Songs> findSongById(Long id) {
        log.info("Find song by id : {}", id);
        Optional<Songs> song = songsRepository.findById(id);
        if(song.isEmpty()){
            log.error("Song not found in db");
            throw new EntityNotFound("Song not found");
        }
        return song;
    }
}
