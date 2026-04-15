package com.pluralsight;

public class CellPhone {
    private int serielNumber; // = 1900998;
    private String model;  //= "Iphone 17 pro max";
    private String carrier; // = "T-Mobile";
    private String phoneNumber; // = "571-555-8989";
    private String owner; // = "Sayed Essapour";

    public CellPhone(){
        //does nothing
        serielNumber = 0;
        model = "";
        carrier = "";
        phoneNumber = "";
        owner = "";

    }

    public void setSerielNumber(int serielNumber){
        this.serielNumber = serielNumber;
    }

    public int getSerielNumber(){
        return this.serielNumber;
    }

    public void setModel(String model){this.model = model;}
    public String getModel(){return this.model;}


    public void setCarrier(String carrier){this.carrier = carrier;}
    public String getCarrier(){return this.carrier;}

    public void setPhoneNumber(String phoneNumber){this.phoneNumber = phoneNumber;}
    public String getPhoneNumber(){return this.phoneNumber;}

    public void setOwner(String owner){this.owner = owner;}
    public String getOwner(){return this.owner;}

}

