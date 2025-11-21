package com.ar.springsecurity.jwt_demo.data_jpa.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
@Entity
@EqualsAndHashCode(callSuper = true)
public class Section extends BaseEntity {
//    @Id
//    @GeneratedValue
//    private Integer id;
    private String name;
    private String sectionOrder;
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @OneToMany(mappedBy = "section")
    private List<Lecture> lectures;
}

