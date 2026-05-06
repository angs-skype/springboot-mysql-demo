package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {

    private final MessageRepository repo;

    public MessageController(MessageRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Message create(@RequestBody Message msg) {
        return repo.save(msg);
    }

    @GetMapping
    public List<Message> getAll() {
        return repo.findAll();
    }
}