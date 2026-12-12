package org.example.proxy.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SalesOfficeRemote extends Remote {
    void showCatalog() throws RemoteException;
    double provideQuote() throws RemoteException;
    void sell() throws RemoteException;
    void providePostSalesService() throws RemoteException;
}

/*
The RMI package enables an object residing in one JVM(or any runtime in general) to invoke objects residing in another runtime.
 This is the essence of the Remote Proxy pattern.
**/
