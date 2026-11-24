package org.example.singleton;

public class SingletonLazyMulltiThreaded {
    private static SingletonLazyMulltiThreaded sc= null;
    private SingletonLazyMulltiThreaded(){}
//    public static synchronized SingletonLazyMulltiThreaded getInstance(){
//        if(sc==null){
//            sc= new SingletonLazyMulltiThreaded();
//        }
//        return sc;
//    }

    public static SingletonLazyMulltiThreaded getInstance(){
        if(sc==null){
            synchronized (SingletonLazyMulltiThreaded.class){
                if(sc==null){
                    sc= new SingletonLazyMulltiThreaded();
                }
            }
        }
        return sc;
    }
}

/*
it is a synchronized method of adding singleton class so that even by mistake if concurrent
threads are trying to create object only one should be succeeded other must receive instance

1. synchronize the whole instance method which is not that feasible as it will make it slow
2. synchronize only the creation block which is much more fast and optimized than previous
**/