package com.ar.springsecurity.jwt_demo.token;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TokenRepository extends JpaRepository<Token,Integer> {

    @Query("""
      SELECT t FROM Token t
      WHERE t.user.id = :id AND (t.expired = false OR t.revoked = false)
      """)
    List<Token> findAllValidTokenById(Integer id);

    Optional<Token> findByToken(String token);
}
