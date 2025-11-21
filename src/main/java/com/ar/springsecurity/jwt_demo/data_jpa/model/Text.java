package com.ar.springsecurity.jwt_demo.data_jpa.model;

import jakarta.persistence.Entity;
import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@Entity
public class Text extends Resource{
    private String content;
}

