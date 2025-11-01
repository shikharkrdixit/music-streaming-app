package com.shikhar.musicstreaming.service;

import com.shikhar.musicstreaming.entity.Playlist;

import java.util.List;

public interface PlaylistService {

    public Playlist createPlaylist(Playlist playlist);

    public Playlist addSongInPlaylist(Long playlistId, Long songId);

    public Playlist removeSongFromPlaylist(Long playlistId, Long songId);

    public List<Playlist> fetchUserPlaylist(Long id);

}
