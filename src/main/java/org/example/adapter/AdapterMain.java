package org.example.adapter;

public class AdapterMain {
    public static void main(String args[]){
        XPay xPay= new XpayImp();
        xPay.setCreditCardNo("4789565874102365");
        xPay.setCustomerName("Max Warner");
        xPay.setCardExpMonth("09");
        xPay.setCardExpYear("25");
        xPay.setCardCVVNo((short)235);
        xPay.setAmount(2565.23);

        XpayD xpayD= new XpayAdapterXpayD(xPay);
        testPayD(xpayD);
    }

    private static void testPayD(XpayD payD){
        System.out.println(payD.getCardOwnerName());
        System.out.println(payD.getCustCardNo());
        System.out.println(payD.getCardExpMonthDate());
        System.out.println(payD.getCVVNo());
        System.out.println(payD.getTotalAmount());
    }
}

/*
-Ask was to add a new pay vendor
-but developer thought ki saara code new leekhne se bohot risk hojaega , abhi purana vendor sahi chlra hai
production
- then developer ne socha kyu na mei existing vaale ko use krke new vaala bana du
-ek adapater laga diya XpayAdapterXpayD jisne liya new vendor ka data and thoda bohot modify krke according
to payX usne payX mei bhej diya

- lekin ye tbhi useful hai jab 2 classes closely related ho or zyada complex differences na ho
**/
