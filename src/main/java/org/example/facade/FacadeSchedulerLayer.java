package org.example.facade;

public class FacadeSchedulerLayer {
    private ScheduleServer scheduleServer;

    public FacadeSchedulerLayer(ScheduleServer scheduleServer){
        this.scheduleServer= scheduleServer;
    }

    public void start(){
        scheduleServer.startBooting();
        scheduleServer.readSystemConfigFile();
        scheduleServer.init();
        scheduleServer.initializeContext();
        scheduleServer.initializeListeners();
        scheduleServer.createSystemObjects();
    }

    public void shutDown(){
        scheduleServer.releaseProcesses();
        scheduleServer.destory();
        scheduleServer.destroySystemObjects();
        scheduleServer.destoryListeners();
        scheduleServer.destoryContext();
        scheduleServer.shutdown();
    }
}
