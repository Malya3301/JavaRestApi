package org.example.resttest;


import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Integer ID;
    @Column(unique = true,  nullable = false)
    private String login;
    @Column (nullable = false)
    private String passwordHash;
    @Column
    private Double money;

    public User(String login, String passwordHash) {
        this.login = login;
        this.passwordHash = passwordHash;
        this.money = 0.0;
    }

    public int getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public User(Integer ID, String passwordHash, String login) {
        this.ID = ID;
        this.passwordHash = passwordHash;
        this.login = login;
        this.money = 0.0;
    }

    public Double getMoney() {
        return money;
    }

    public void setMoney(Double money) {
        this.money = money;
    }

    public User(){
        this.money = 0.0;
    }

}
