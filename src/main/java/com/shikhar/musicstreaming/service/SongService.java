package com.shikhar.musicstreaming.service;

import com.shikhar.musicstreaming.entity.Songs;

import java.util.List;
import java.util.Optional;

public interface SongService {
    public Songs addSong(Songs song);

    public List<Songs> searchForaSong(String title, String artist, String genre);

    public Optional<Songs> findSongById(Long id);
}
