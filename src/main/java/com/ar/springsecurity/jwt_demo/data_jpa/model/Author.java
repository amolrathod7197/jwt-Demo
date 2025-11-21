package com.ar.springsecurity.jwt_demo.data_jpa.model;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Entity
@Data
public class Author extends BaseEntity{
//    @Id
//    @GeneratedValue
//    private Integer Id;
//            (strategy = GenerationType.TABLE,
//    generator = "author_id_gen")
//    @TableGenerator(name = "author_id_gen",
//            pkColumnName = "id_name",
//            pkColumnValue = "id_value",
//            allocationSize = 1)
//    @SequenceGenerator(name = "author_sequence",
//    sequenceName = "author_sequence",
//    allocationSize = 1)

    private String firstName;
    private String lastName;
    private String email;
    private int age;
    @ManyToMany(mappedBy = "authors")
    private List<Course> courses;

}
