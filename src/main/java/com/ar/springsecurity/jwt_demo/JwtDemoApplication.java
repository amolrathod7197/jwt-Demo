package com.ar.springsecurity.jwt_demo;

import com.ar.springsecurity.jwt_demo.data_jpa.model.Author;
import com.ar.springsecurity.jwt_demo.data_jpa.model.Video;
import com.ar.springsecurity.jwt_demo.data_jpa.repository.AuthorRepository;
import com.ar.springsecurity.jwt_demo.data_jpa.repository.VideoRepository;
import com.ar.springsecurity.jwt_demo.data_jpa.specification.AuthorSpecification;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class JwtDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(JwtDemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner commandLineRunner(
            AuthorRepository repository,
            VideoRepository videoRepository
    ) {
        return args -> {

            /*for(int i=0; i<100;i++) {
                Faker faker= new Faker();
                var author = Author.builder()
                        .firstName(faker.name().firstName())
                        .lastName(faker.name().lastName())
                        .age(faker.number().numberBetween(19,60))
                        .email("amol"+i+"@gmail.com")
                        .build();
                repository.save(author);
            }*/
            /*var video = Video.builder()
                    .name("video1")
                    .length(1000)
                    .build();

            videoRepository.save(video);*/
//            int count = repository.updateAge(100,2);
//            System.out.println("count:: "+ count);

            Specification<Author> spec = Specification
                    .where(AuthorSpecification.hasAge(41))
                    .and(AuthorSpecification.firstNameStartWith("e"));

            repository.findAll(spec).forEach(System.out::println);

        };
    }
}
