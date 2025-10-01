package org.example;

public class Account {
    private int Accno;
    private String AccountHolderName;
    public Account(){

    }

    public int getAccno() {
        return Accno;
    }

    public void setAccno(int accno) {
        Accno = accno;
    }

    public void setAccountHolderName(String accountHolderName) {
        AccountHolderName = accountHolderName;
    }

    public String getAccountHolderName() {
        return AccountHolderName;
    }
}
