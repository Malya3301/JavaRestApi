package org.example.resttest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;

@org.springframework.stereotype.Service
public class Service {

    @Autowired
    private final IRepository repository;

    @Autowired
    private final PasswordEncoder encoder;

    public Service(IRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    public String getHash(String password) {
        return encoder.encode(password);
    }

    public String getHash(RegDTO regDTO) {
        User temp = repository.findByLogin(regDTO.getLogin()).get();
        return temp.getPasswordHash();
    }

    public boolean checkPassword(String rawPassword, String hashedPassword) {
        return encoder.matches(rawPassword, hashedPassword);
    }

    public void payment(String login, String amount) {
        User user = repository.findByLogin(login).get();
        if(user.getMoney()!=null) {
            user.setMoney(user.getMoney() + Float.parseFloat(amount));
        } else {
            user.setMoney(Double.valueOf(amount));
        }
        System.out.println("User: " + user + " have " +  user.getMoney());
        repository.save(user);
    }

    public User findByLogin(String login) {
        System.out.println("Username : " + login);
        try {
            return repository.findByLogin(login).get();
        } catch (Exception e) {
            return null;
        }
    }

    public void save(String login, String rawPassword) {
        User temp = new User(login, encoder.encode(rawPassword));
        temp.setMoney(0.0);
        repository.save(temp);
        System.out.println("User " + login + " save success.");
    }

}
