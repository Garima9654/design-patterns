package org.example.observer;

import java.util.List;

public class CommentaryObject implements Commentary, Subject{

    private String desc;
    private final List<Observer> observerList;
    private final String subjectDetails;

    public CommentaryObject(List<Observer> observerList, String subjectDetails) {
        this.observerList = observerList;
        this.subjectDetails = subjectDetails;
    }

    @Override
    public void setDesc(String desc) {
        this.desc= desc;
    }

    @Override
    public void subscribeObserver(Observer observer) {
        observerList.add(observer);
    }

    @Override
    public void unSubscribeObserver(Observer observer) {
        int index = observerList.indexOf(observer);
        observerList.remove(index);
    }

    @Override
    public void notifyObservers() {
        System.out.println();
        for (Observer o: observerList){
            o.update(desc);
        }
    }

    @Override
    public String subjectDetails() {
        return subjectDetails;
    }
}
