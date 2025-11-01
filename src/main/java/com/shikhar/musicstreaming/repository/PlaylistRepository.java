package com.shikhar.musicstreaming.repository;

import com.shikhar.musicstreaming.entity.Playlist;
import com.shikhar.musicstreaming.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PlaylistRepository extends JpaRepository<Playlist, Long> {

    List<Playlist> findByUser(User user);
}
