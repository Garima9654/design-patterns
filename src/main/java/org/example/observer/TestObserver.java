package org.example.observer;

import java.util.ArrayList;

public class TestObserver {
    public static void main(String[] args){
        Subject subject = new CommentaryObject(new ArrayList<>(), "Soccer Match [2014AUG24]");
        Observer observer= new SmsUsers(subject, "adam Warner [Ney York]");
        observer.subscribe();
        System.out.println();
        Observer observer2 = new SmsUsers(subject, "Tim Ronney [London]");
        observer2.subscribe();
        Commentary cObject = ((Commentary)subject);
        cObject.setDesc("Welcome to live Soccer match");
        cObject.setDesc("Current score 0-0");
        System.out.println();
        observer2.unSubscribe();
        System.out.println();
        cObject.setDesc("It’s a goal!!");
        cObject.setDesc("Current score 1-0");
        System.out.println();
        Observer observer3 = new SmsUsers(subject, "Marrie [Paris]");
        observer3.subscribe();
        System.out.println();
        cObject.setDesc("It’s another goal!!");
        cObject.setDesc("Half-time score 2-0");
    }
}

/*
isme different observers subscribe krte hai subject ko or koi event hone pe subject ko observers ko notify krna hota hai ki ye event ha hai
sirf subscribed users ko
-jaise yaha pe ek soccer match ki subscription hai joki subject hai
- logo ne subscription (jo ki observers hai) li or unhe har event pe notify kiya
**/