package Hotel;

import Hotel.Core.GuestBill;
import Hotel.Core.Hotel;

import java.util.Scanner;

public class HotelApp {
    public static void main(String[] args) {
        implementFunctions();
    }

    private static void implementFunctions(){
        Scanner sc = new Scanner(System.in);
        Hotel hotel = new Hotel();

        System.out.print("Enter the name of the hotel : ");
        hotel.hotelName = sc.nextLine();

        System.out.print("Enter the name of the guest : ");
        String guestName = sc.nextLine();

        System.out.print("Enter the per night cost of the room : ");
        double roomCharge = sc.nextDouble();

        System.out.print("Enter the food charge : ");
        double foodCharge = sc.nextDouble();

        System.out.print("Enter the service charge : ");
        double serviceCharge = sc.nextDouble();
        System.out.println("");

        GuestBill guestBill = new GuestBill(guestName,roomCharge,foodCharge,serviceCharge);

        System.out.println("Hotel name : " + hotel.hotelName);
        System.out.println("Guest name : " + guestName);
        guestBill.generateFinalBill();
    }
}
