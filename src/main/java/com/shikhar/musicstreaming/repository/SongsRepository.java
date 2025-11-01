package com.shikhar.musicstreaming.repository;

import com.shikhar.musicstreaming.entity.Songs;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface SongsRepository extends JpaRepository<Songs, Long>, JpaSpecificationExecutor<Songs> {
}
