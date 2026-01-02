package com.example.Excel_operation.Entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;

}
