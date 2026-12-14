package com.example;

public class App {

    public String getMessage() {
        return "Enterprise CI/CD Pipeline is running!";
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.getMessage());
    }
}
