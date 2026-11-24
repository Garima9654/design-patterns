package org.example.singleton;

public class SingletonEager {
    private static SingletonEager sc= null;
    private SingletonEager(){}
    public static SingletonEager getInstance(){
        if(sc==null){
            sc= new SingletonEager();
        }
        return sc;
    }
}

/*
Create object even if it is not being called
it is not thread safe
**/
