package org.example.facade;

public class WithFacade {
    public static void main(String args[]){
        ScheduleServer scheduleServer= new ScheduleServer();
        FacadeSchedulerLayer facadeSchedulerLayer= new FacadeSchedulerLayer(scheduleServer);
        facadeSchedulerLayer.start();
        System.out.println("Start working......");
        System.out.println("After work done.........");

        facadeSchedulerLayer.shutDown();
    }
}

/*
- isme with facade bohot abstract ban chuke hai methods client ko ab unecessary chize implement krne ki
need nhi hai
- or developers behind the scenes agar kuch methods add ya remove kare uska client ko nhi pata chal paega
**/
