package com.nts.ntswebiste.dto;

import org.springframework.stereotype.Component;

@Component
public class NtsEntityDto {

    private String name;
    private String email;
    private long phonenumber;
    private String course;
    private String city;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getPhonenumber() {
        return phonenumber;
    }

    public void setPhonenumber(long phonenumber) {
        this.phonenumber = phonenumber;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "NtsEntityDto{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phonenumber=" + phonenumber +
                ", course='" + course + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
