package com.ar.springsecurity.jwt_demo.data_jpa.repository;

import com.ar.springsecurity.jwt_demo.data_jpa.model.Video;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VideoRepository extends JpaRepository<Video,Integer> {
}
