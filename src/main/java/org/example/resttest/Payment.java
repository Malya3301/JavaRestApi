package org.example.resttest;

public class Payment {
    private String login;
    private double money;
    public Payment(String login, double money){
        this.login = login;
        this.money = money;
    }
    public Payment(){}

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public double getMoney() {
        return money;
    }

    public void setMoney(double money) {
        this.money = money;
    }
}
