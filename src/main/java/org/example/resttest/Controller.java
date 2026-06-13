package org.example.resttest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class Controller {
    @Autowired
    private final Service service;

    public Controller(Service service) {
        this.service = service;
    }

    @PostMapping("/check")
    public String getLogin(@RequestBody RegDTO regDTO) {
        User user = service.findByLogin(regDTO.getLogin());

        // Сравниваем сырой пароль с хешем в базе через encoder
        if (service.checkPassword(regDTO.getRawPassword(), user.getPasswordHash())) {
            return "success";
        } else {
            return "fail";
        }
    }

    @GetMapping("/check/{login}")
    public String getLogin(@PathVariable("login") String login) {
        if(service.findByLogin(login) == null) {
            System.out.println("name is free");
            return "free";
        } else  {
            System.out.println("name is used");
            return "used";
        }
    }

    @PostMapping("/payment/{login}")
    public String payment(@PathVariable String login, @RequestBody String amount) {
        service.payment(login, amount);
        return "success";
    }

    @GetMapping("/getMoney/{login}")
    public String getMoney(@PathVariable String login) {
        System.out.println("getting money");
        if (service.findByLogin(login).getMoney() == null) {
            return "0.0";
        }else {
            return service.findByLogin(login).getMoney().toString();
        }
    }

    @PostMapping
    public String post(@RequestBody RegDTO regDTO) {
        service.save(regDTO.getLogin(), regDTO.rawPassword);
        return "post-".concat(regDTO.getLogin());
    }
}
