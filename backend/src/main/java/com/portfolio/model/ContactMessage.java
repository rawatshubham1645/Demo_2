package com.portfolio.model;

import java.time.Instant;

public class ContactMessage {
  private String name;
  private String email;
  private String message;
  private Instant createdAt;

  public ContactMessage() {}

  public ContactMessage(String name, String email, String message, Instant createdAt) {
    this.name = name;
    this.email = email;
    this.message = message;
    this.createdAt = createdAt;
  }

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

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public Instant getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(Instant createdAt) {
    this.createdAt = createdAt;
  }
}

