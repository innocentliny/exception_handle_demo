package com.example.user.controller;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UserRequest {
    @NotBlank(message = "Name is required")
    @Size(min=8, max=20, message="Name length is between 8 and 20")
    private String name;

    @Min(value = 18, message = "Must be at least 18")
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // @JsonCreator
    // public UserRequest(
    //         @NotBlank(message = "Name is required") 
    //         @Size(min = 8, max = 20, message = "Name length is between 8 and 20") 
    //         @JsonProperty
    //         String name,
    //         @Min(value = 18, message = "Must be at least 18") 
    //         @JsonProperty
    //         int age) {
    //     this.name = name;
    //     this.age = age;
    // }
    
}