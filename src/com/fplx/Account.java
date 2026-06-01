package com.fplx;

public class Account {
    private  String idCard;
    private  String userName;
    private  String passWord;
    private  char sex;
    private  double money;
    private  double limit;

    public void setIdCard(String idCard) {
        this.idCard = idCard;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    public void setSex(char sex) {
        this.sex = sex;
    }

    public void setMoney(double money) {
        this.money = money;
    }

    public void setLimit(double limit) {
        this.limit = limit;
    }

    public String getIdCard() {
        return idCard;
    }

    public String getUserName() {
        return userName+(sex=='男'?"先生":"女士");
    }

    public String getPassWord() {
        return passWord;
    }

    public char getSex() {
        return sex;
    }

    public double getMoney() {
        return money;
    }

    public double getLimit() {
        return limit;
    }
}
