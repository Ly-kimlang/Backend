
package com.example.demo;

public class StudentResponse {

    private int id;
    private String name;
    private int age;
    private String major;
    private String address;
    private String email;

    public StudentResponse(
            int id, String name, int age,
            String major, String address, String email) {

        this.id = id;
        this.name = name;
        this.age = age;
        this.major = major;
        this.address = address;
        this.email= email;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getMajor() {
        return major;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
