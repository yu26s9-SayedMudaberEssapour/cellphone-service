package com.pluralsight;
import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(){
        CellPhone sayedCellphone = new CellPhone();

        //here I am making the scanner
        Scanner scanner = new Scanner(System.in);

        //asking the user for seriel number
        System.out.println("What is the serial number? ");
        int serielNumber = scanner.nextInt();
        scanner.nextLine();

        //Asking for the model of the phone
        System.out.println("What model is the phone? ");
        String modelOfPhone = scanner.nextLine();

        //ASKING WHO IS THE carrier
        System.out.println("Who is the carrier? ");
        String carrierProvider = scanner.nextLine();

        //asking what is the phone number
        System.out.println("What is the phone number? ");
        String phoneNum = scanner.nextLine();

        //asking Who is the owner of the phone
        System.out.println("Who ois the owner of the phone? ");
        String phoneOwner = scanner.nextLine();


        //these are setters that will be setting values given by the user
        sayedCellphone.setSerielNumber(serielNumber);
        sayedCellphone.setCarrier(carrierProvider);
        sayedCellphone.setModel(modelOfPhone);
        sayedCellphone.setOwner(phoneOwner);
        sayedCellphone.setPhoneNumber(phoneNum);


        //Now I will use getters to print out

        String printCarrier = sayedCellphone.getCarrier();
        String printModel = sayedCellphone.getModel();
        String printOwner = sayedCellphone.getOwner();
        String printPhoneNum = sayedCellphone.getPhoneNumber();
        int printSN = sayedCellphone.getSerielNumber();

        //now printing each one:

        System.out.println("Seriel Number: " + printSN);
        System.out.println("Model: "+ printModel);
        System.out.println("Carrier: "+ printCarrier);
        System.out.println("Phone Number: "+ printPhoneNum);
        System.out.println("Owner: "+ printOwner);


    }
}
