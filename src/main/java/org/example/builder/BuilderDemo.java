package org.example.builder;

public class BuilderDemo {
    public static void main(String args[]){
        BuilderImp builderImp= new BuilderImp.Builder("ravi", "ravi@gmail.com")
                .address("abc street")
                .age(25)
                .isActive(true)
                .phone("9999999999")
                .build();
    }
}

/*
use builder if multiple optional fields are there and avoid creating multiple
different parameter constructors.

The Builder Design Pattern is a creational design pattern used to construct complex objects step by step,
particularly when a class has multiple optional fields.
**/
