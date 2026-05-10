package com.vcube.thymleaf.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Contact {

 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private int id;

 @NotBlank(message = "Name cannot be empty")
 @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only letters")
 private String name;

 @NotBlank(message = "Phone number cannot be empty")
 @Pattern(regexp = "^[0-9]{1,12}$", message = "Phone must contain only numbers and max 12 digits")
 private String phone;

 @NotBlank(message="Email cannot be empty")
 @Email(message="Enter valid email")
 @Pattern(regexp="^[^\\s]+@[^\\s]+\\.[^\\s]+$", message="Email cannot contain spaces")
 private String email;

 public int getId() {
  return id;
 }

 public void setId(int id) {
  this.id = id;
 }

 public String getName() {
  return name;
 }

 public void setName(String name) {
  this.name = name;
 }

 public String getPhone() {
  return phone;
 }

 public void setPhone(String phone) {
  this.phone = phone;
 }

 public String getEmail() {
  return email;
 }

 public void setEmail(String email) {
  this.email = email;
 }

}