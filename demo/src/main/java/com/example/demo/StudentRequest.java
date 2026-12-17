
package com.example.demo;

import jakarta.validation.constraints.*;

public class StudentRequest {

    @NotBlank(message = "Student name is required!")
    @Size(min=2,max=50,
    message = "Name must be between 2 and 50 characters!")
    private String name;

    @NotBlank( message="Email cannot be empty!")
    @Email (message ="Email format is invalid!")
    private String email;

    @NotNull(message="Age is required!")
    @Min(value = 18, message = "Age must be at least 18!")
    @Max(value = 100, message = "Age cannot exceed 100!")
    private Integer age;

    @NotBlank(message = "Please, Enter your major!!")
    @Size(min=2,max=30, message="Major must be between 2 and 30 characters!")
    private String major;

    private String address;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
