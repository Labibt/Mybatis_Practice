package com.example.Mybatis_Practice.models;

import lombok.Data;

@Data
public class Student {
    private Integer id;
    private String name;
    private String branch;
    private Double percentage;
    private String phone;
    private String email;
}
