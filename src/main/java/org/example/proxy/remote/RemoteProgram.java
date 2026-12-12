package org.example.proxy.remote;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class RemoteProgram {
    public RemoteProgram(){ }

    public static void main(String[] args){
        try{
            SalesOfficeRemoteImp salesOffice= new SalesOfficeRemoteImp();
            SalesOfficeRemote salesOfficeRemote= (SalesOfficeRemote) UnicastRemoteObject.exportObject(salesOffice, 0);

            Registry registry= LocateRegistry.getRegistry();
            registry.bind("mySalesOffice", salesOfficeRemote);
        } catch(Exception e){         System.err.println("RemoteProgram Server exception:"+e.toString());
            e.printStackTrace();
        }
    }
}

/*
We will take the example a Remote Office vs Local Office for sales. A Remote Office is one which is located in a far away place.
 Let’s assume it provides the services of showing the catalogs, providing quotes, selling the items, and providing post sales service.
 But that does not mean you have to visit the remote store. How about a local office, that allows you to have access to the mentioned services?

Note that this local office does not really do the work, rather it takes your request, for instance, of selling something to you.
The request is then forwarded to the actual remote office, where the actual action of selling happens.
The local office then receives the sold item from the remote office, and hands it over to you.
**/
