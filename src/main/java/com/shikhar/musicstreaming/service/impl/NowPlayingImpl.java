package com.shikhar.musicstreaming.service.impl;

import com.shikhar.musicstreaming.CustomException.EntityNotFound;
import com.shikhar.musicstreaming.CustomException.ValidationException;
import com.shikhar.musicstreaming.entity.NowPlayingEntity;
import com.shikhar.musicstreaming.entity.Songs;
import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.enums.SongStatus;
import com.shikhar.musicstreaming.repository.NowPlayingRepository;
import com.shikhar.musicstreaming.service.NowPlaying;
import com.shikhar.musicstreaming.service.SongService;
import com.shikhar.musicstreaming.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.Optional;

@Service
@Slf4j
public class NowPlayingImpl implements NowPlaying {

    @Autowired
    private UserService userService;

    @Autowired
    private SongService songService;

    @Autowired
    private NowPlayingRepository nowPlayingRepo;

    @Override
    public NowPlayingEntity changeState(Long userId, Long songId, SongStatus status) {
        Optional<NowPlayingEntity> nowPlaying = currentPlaying(userId);
        if (nowPlaying.isEmpty()) {
            log.info("Playing a new song with sondID : {}", songId);
            return playANewSong(userId, songId);
        }

        nowPlaying.get().setSongStatus(status);

        if(!nowPlaying.get().getSong().getId().equals(songId)) {
            Songs song = fetchSongById(songId);
            nowPlaying.get().setSong(song);
            nowPlaying.get().setSongStatus(SongStatus.PLAYING);
        }
        log.info("Saving data for songId : {} , status : {} , userID : {}", songId, status, userId);
        log.debug("Saving data {}", nowPlaying.get());
        return nowPlayingRepo.save(nowPlaying.get());
    }

    private NowPlayingEntity playANewSong(Long userId, Long songId) {
        User user = userService.findUserById(userId).orElseThrow( () -> new EntityNotFoundException("User does not exist"));
        Songs song = songService.findSongById(songId).orElseThrow(() -> new EntityNotFoundException("Song does not exist"));
        NowPlayingEntity nowPlayingEntity = NowPlayingEntity.builder().user(user)
                .songStatus(SongStatus.PLAYING)
                .song(song).build();
        return nowPlayingRepo.save(nowPlayingEntity);
    }

    private Songs fetchSongById(Long songId) {
        Songs song = songService.findSongById(songId).orElseThrow(() -> new EntityNotFoundException("Song does not exist"));
        return song;
    }


    @Override
    public Optional<NowPlayingEntity> currentPlaying(Long userId) {
        Optional<User> user = userService.findUserById(userId);
        if(user.isEmpty()) {
            log.error("User not found in db");
            throw new ValidationException("User not found");
        }
        return nowPlayingRepo.findByUserId(userId);
    }
}
