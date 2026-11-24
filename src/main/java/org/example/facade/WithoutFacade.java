package org.example.facade;

public class WithoutFacade {
    public static void main(String args[]){
        ScheduleServer scheduleServer= new ScheduleServer();
        scheduleServer.startBooting();
        scheduleServer.readSystemConfigFile();
        scheduleServer.init();
        scheduleServer.initializeContext();
        scheduleServer.initializeListeners();
        scheduleServer.createSystemObjects();
        System.out.println("Start working......");
        System.out.println("After work done.........");

        scheduleServer.releaseProcesses();
        scheduleServer.destory();
        scheduleServer.destroySystemObjects();
        scheduleServer.destoryListeners();
        scheduleServer.destoryContext();
        scheduleServer.shutdown();
    }
}

/*
-isme bohot complexities hai , client ko saare methods one by one chalane padhenge sabki use need bhi nhi
hai
-or agar developer jab bhi methods add krna chahega use client ko prior batana padhega ki aap sab ye add
krlo
**/
