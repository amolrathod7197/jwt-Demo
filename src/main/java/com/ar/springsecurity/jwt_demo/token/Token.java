package com.ar.springsecurity.jwt_demo.token;

import com.ar.springsecurity.jwt_demo.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Token {

    @Id
    @GeneratedValue
    private Integer id;
    private String token;
    @Enumerated(EnumType.STRING)
    private TokenType tokenType;
    private boolean expired;
    private boolean revoked;

    @ManyToOne/*(fetch = FetchType.LAZY)*/
    @JoinColumn(name = "USER_ID")
    private User user;
}
