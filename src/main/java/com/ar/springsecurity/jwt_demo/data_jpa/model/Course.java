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
@EqualsAndHashCode(callSuper = true)
@Entity
public class Course extends BaseEntity {
//    @Id
//    @GeneratedValue
//    private Integer id;
    private String name;
    private String description;

    @ManyToMany
    @JoinTable(
            name = "authors_cources",
            joinColumns = {
                    @JoinColumn(name = "course_id")
            },
            inverseJoinColumns = {
                    @JoinColumn(name = "author_id")
            }
    )
    private List<Author> authors;

    @OneToMany(mappedBy = "course")
    private List<Section> sections;
}
