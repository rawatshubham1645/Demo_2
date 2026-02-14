package com.portfolio.controller;

import com.portfolio.model.ApiResponse;
import com.portfolio.model.ContactMessage;
import com.portfolio.model.ContactRequest;
import com.portfolio.service.ContactService;
import java.io.IOException;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ContactController {
  private final ContactService contactService;

  public ContactController(ContactService contactService) {
    this.contactService = contactService;
  }

  @PostMapping("/contact")
  public ApiResponse submit(@RequestBody ContactRequest request) throws IOException {
    contactService.save(request);
    return new ApiResponse("Message saved.");
  }

  @GetMapping("/messages")
  public List<ContactMessage> listMessages() throws IOException {
    return contactService.getAll();
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ApiResponse> handleBadRequest(IllegalArgumentException ex) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(ex.getMessage()));
  }
}

