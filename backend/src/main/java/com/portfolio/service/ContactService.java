package com.portfolio.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.portfolio.model.ContactMessage;
import com.portfolio.model.ContactRequest;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
  private final ObjectMapper objectMapper;
  private final Path storagePath = Path.of("data", "messages.jsonl");

  public ContactService(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  public ContactMessage save(ContactRequest request) throws IOException {
    validate(request);
    ContactMessage message =
        new ContactMessage(
            request.getName().trim(),
            request.getEmail().trim(),
            request.getMessage().trim(),
            Instant.now());

    Files.createDirectories(storagePath.getParent());
    String json = objectMapper.writeValueAsString(message);
    Files.writeString(
        storagePath,
        json + System.lineSeparator(),
        StandardCharsets.UTF_8,
        StandardOpenOption.CREATE,
        StandardOpenOption.APPEND);

    return message;
  }

  public List<ContactMessage> getAll() throws IOException {
    if (!Files.exists(storagePath)) {
      return List.of();
    }

    List<String> lines = Files.readAllLines(storagePath, StandardCharsets.UTF_8);
    List<ContactMessage> messages = new ArrayList<>();
    for (String line : lines) {
      if (!line.isBlank()) {
        messages.add(objectMapper.readValue(line, ContactMessage.class));
      }
    }
    return messages;
  }

  private void validate(ContactRequest request) {
    if (request == null
        || isBlank(request.getName())
        || isBlank(request.getEmail())
        || isBlank(request.getMessage())) {
      throw new IllegalArgumentException("Name, email, and message are required.");
    }
  }

  private boolean isBlank(String value) {
    return value == null || value.trim().isEmpty();
  }
}

