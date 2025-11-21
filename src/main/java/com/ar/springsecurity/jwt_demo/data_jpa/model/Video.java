package com.ar.springsecurity.jwt_demo.data_jpa.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@Entity
//@PrimaryKeyJoinColumn(name = "video_id") for rename the join column primary and foreign key in Joined strategy
public class Video extends Resource {
    private int length;
}

