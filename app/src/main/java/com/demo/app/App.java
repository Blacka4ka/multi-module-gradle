package com.demo.app;

import com.demo.core.Service;

public class App {
    public static void main(String[] args){
        System.out.println("Starting APP module");

        String message = Service.getGreeting();
        System.out.println("Get message: " + message);
    }
}