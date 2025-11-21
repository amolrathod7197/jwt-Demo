package com.ar.springsecurity.jwt_demo.data_jpa.model.embedded;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "_Order")
public class Order {

    @EmbeddedId
    private OrderId id;
    private String orderInfo;
    private String orderName;
    @Embedded
    private Address address;

}
