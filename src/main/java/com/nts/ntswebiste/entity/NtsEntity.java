//package com.nts.ntswebiste.entity;
//
//import jakarta.persistence.*;
//
//@Entity
//@Table(name = "Enquiry")
//public class NtsEntity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private int id;
//
//    private String name;
//    private String email;
//    private long phonenumber;
//    private String course;
//    private String city;
//    private String password;
//
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public long getPhonenumber() {
//        return phonenumber;
//    }
//
//    public void setPhonenumber(long phonenumber) {
//        this.phonenumber = phonenumber;
//    }
//
//    public String getCourse() {
//        return course;
//    }
//
//    public void setCourse(String course) {
//        this.course = course;
//    }
//
//    public String getCity() {
//        return city;
//    }
//
//    public void setCity(String city) {
//        this.city = city;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    @Override
//    public String toString() {
//        return "NtsEntity{" +
//                "id=" + id +
//                ", name='" + name + '\'' +
//                ", email='" + email + '\'' +
//                ", phonenumber=" + phonenumber +
//                ", course='" + course + '\'' +
//                ", city='" + city + '\'' +
//                ", password='" + password + '\'' +
//                '}';
//    }
//}
