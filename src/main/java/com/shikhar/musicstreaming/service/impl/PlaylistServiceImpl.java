package com.shikhar.musicstreaming.service.impl;

import com.shikhar.musicstreaming.CustomException.EntityNotFound;
import com.shikhar.musicstreaming.CustomException.ValidationException;
import com.shikhar.musicstreaming.entity.Playlist;
import com.shikhar.musicstreaming.entity.Songs;
import com.shikhar.musicstreaming.entity.User;
import com.shikhar.musicstreaming.repository.PlaylistRepository;
import com.shikhar.musicstreaming.service.PlaylistService;
import com.shikhar.musicstreaming.service.SongService;
import com.shikhar.musicstreaming.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

@Service
@Slf4j
public class PlaylistServiceImpl implements PlaylistService {

    @Autowired
    PlaylistRepository playlistRepo;

    @Autowired
    UserService userService;

    @Autowired
    SongService songService;

    @Override
    public Playlist createPlaylist(Playlist playlist) {

        validatePlaylist(playlist);
        return playlistRepo.save(playlist);
    }

    private void validatePlaylist(Playlist playlist) {
        User user = playlist.getUser();

        if(user == null || userService.viewUserProfileByUsername(user.getUsername()) == null){
            throw new EntityNotFound("User does not exist");
        }

        Set<Songs> songs = playlist.getSongs();

        for(Songs song : songs) {
            String[] artist = song.getArtists();
            if(songService.searchForaSong(song.getTitle(), artist[0], song.getGenre())==null){
                throw new ValidationException("Song does not exist");
            }
        }
    }

    @Override
    public Playlist addSongInPlaylist(Long playlistId, Long songId) {

        if(playlistRepo.findById(playlistId).isEmpty() || songService.findSongById(songId).isEmpty()){
            throw new ValidationException("Incorrect data provided");
        }

        Songs song = songService.findSongById(songId).get();
        Playlist playlist = playlistRepo.findById(playlistId).get();
        playlist.getSongs().add(song);
        return playlistRepo.save(playlist);
    }

    @Override
    public Playlist removeSongFromPlaylist(Long playlistId, Long songId) {
        if(playlistRepo.findById(playlistId).isEmpty() || songService.findSongById(songId).isEmpty()){
            throw new EntityNotFound("Incorrect data provided");
        }

        Playlist playlist = playlistRepo.findById(playlistId).get();
        Boolean isSongPresent = checkplaylist(playlist, songId);

        if(!isSongPresent) return playlist;

        Songs song = songService.findSongById(songId).get();
        playlist.getSongs().remove(song);
        return playlistRepo.save(playlist);
    }

    private Boolean checkplaylist(Playlist playlist, Long songId) {

        Set<Songs> songs = playlist.getSongs();

        boolean isSongPresent = false;

        for(Songs song : songs) {
            if(Objects.equals(song.getId(), songId)) {
                isSongPresent = true;
                break;
            }
        }

        return isSongPresent;
    }

    @Override
    public List<Playlist> fetchUserPlaylist(Long id) {
        Optional<User> user = userService.findUserById(id);
        if (user.isEmpty()) {
            log.error("UserId not found in db");
            throw new EntityNotFound("User not found");
        }
    return playlistRepo.findByUser(user.get());
    }
}
