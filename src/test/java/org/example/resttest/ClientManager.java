package org.example.resttest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientManager {

    @GetMapping
    public String hello() {
        return "hello";
    }
}
