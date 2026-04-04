package Hotel;

import Hotel.Core.GuestBill;
import Hotel.Core.Hotel;

import java.util.Scanner;



public class HotelApp {
    public static void main(String[] args) {
        manageRoom();
    }

    private static void manageRoom(){
        Hotel hotel = new Hotel();
        GuestDetails guestDetails = new GuestDetails();
        bookingDetails(guestDetails, hotel);
        GuestBill guestBill = new GuestBill(hotel,guestDetails);


        guestBill.generateBill();
        guestBill.printBill();
    }

    private static void bookingDetails(GuestDetails guestDetails, Hotel hotel) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the name of the hotel : ");
        hotel.hotelName = sc.nextLine();

        System.out.print("Enter the name of the guest : ");
       guestDetails.guestName = sc.nextLine();

        System.out.print("Enter the per night cost of the room : ");
        guestDetails.roomCharges = sc.nextDouble();

        System.out.print("Enter the food charge : ");
        guestDetails.foodCharges = sc.nextDouble();

        System.out.print("Enter the service charge : ");
        guestDetails.serviceCharges = sc.nextDouble();
        System.out.println("");
    }
}
