package com.mycompany.cinemax;

public class signUpPath {

    private String fullName, userName, email, password, payment;

    private char KeyChar;

    public signUpPath(String fullName, String userName, String email, 
            String password) {
        
        this.fullName = fullName;
        this.userName = userName;
        this.email = email;
        this.password = password;
    }

    public char getKeyChar() {
        return KeyChar;
    }

    public void setKeyChar(char KeyChar) {
        this.KeyChar = KeyChar;
    }

    // getter and setter for payment
    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    // getter and setter for fullName
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    // getter and setter for userName
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    // getter and setter for email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // getter and setter for password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
