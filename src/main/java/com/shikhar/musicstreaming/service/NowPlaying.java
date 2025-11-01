package com.shikhar.musicstreaming.service;

import com.shikhar.musicstreaming.entity.NowPlayingEntity;
import com.shikhar.musicstreaming.enums.SongStatus;

import java.util.Optional;

public interface NowPlaying {

    public NowPlayingEntity changeState(Long userId, Long songId, SongStatus status);

    public Optional<NowPlayingEntity> currentPlaying(Long userId);
}
