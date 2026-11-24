package org.example.observer;

public class SmsUsers implements Observer{
    private final Subject subject;
    private String desc;
    private String userInfo;

    public SmsUsers(Subject subject, String userInfo) {
        if(subject==null){
            throw new IllegalArgumentException("No publisher found");
        }
        this.subject= subject;
        this.userInfo= userInfo;
    }

    @Override
    public void update(String desc) {
        this.desc= desc;

    }

    @Override
    public void subscribe() {
        System.out.println("Subscribing "+userInfo+" to "+subject.subjectDetails()+" ...");
        this.subject.subscribeObserver(this);
        System.out.println("Subscribed Successfully");
    }

    @Override
    public void unSubscribe() {
        System.out.println("Unsubscribing "+userInfo+" to "+subject.subjectDetails()+" ...");
        this.subject.unSubscribeObserver(this);
        System.out.println("Unsubscribed successfully.");
    }
}
