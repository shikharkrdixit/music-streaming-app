package com.shikhar.musicstreaming.repository;


import com.shikhar.musicstreaming.entity.NowPlayingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NowPlayingRepository extends JpaRepository<NowPlayingEntity, Long> {

    Optional<NowPlayingEntity> findByUserId(Long userId);
}
