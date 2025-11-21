package com.ar.springsecurity.jwt_demo.data_jpa.repository;

import com.ar.springsecurity.jwt_demo.data_jpa.model.Author;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author,Integer>, JpaSpecificationExecutor {

    @Modifying
    @Transactional
    @Query("update Author a set a.age=:age where id=:id")
    int updateAge(int age,int id);

//    select * from author where first_name = 'Amol';
    List<Author> findAllByFirstName(String fname);

    List<Author> findAllByFirstNameIgnoreCase(String fname);

//    select * from author where first_name like '%Amol%';
    List<Author> findAllByFirstNameContainingIgnoreCase(String fname);

    //    select * from author where first_name like 'A%';
    List<Author> findAllByFirstNameStartsWithIgnoreCase(String fname);

    //    select * from author where first_name like '%A';
    List<Author> findAllByFirstNameEndsWithIgnoreCase(String fname);

    //    select * from author where first_name in('a','b','c');
    List<Author> findAllByFirstNameInIgnoreCase(List<String> fname);
}
