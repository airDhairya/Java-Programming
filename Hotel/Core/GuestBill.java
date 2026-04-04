package Hotel.Core;
import Hotel.Services.*;
import Hotel.GuestDetails;
public class GuestBill extends Bill{
    private double finalBill;
    GuestDetails guestDetails;
    Hotel hotel;
    public GuestBill(Hotel hotel,GuestDetails guestDetails){
        super(guestDetails.guestName, guestDetails.roomCharges, guestDetails.foodCharges, guestDetails.serviceCharges);
        this.guestDetails = guestDetails;
        this.hotel = hotel;
    }
    public void generateBill(){
        DiscountService discountService = new DiscountService();
        double totalBill = calculateBill();
        finalBill = discountService.applyDiscount(totalBill, 15);

        if(totalBill > 5000){
            System.out.println("Discount applied");
        } else {
            System.out.println("Discount not applicable");
        }
        System.out.println("Original bill is : ₹" + totalBill);
        System.out.println("The final bill after applying discount is : ₹" + finalBill);
    }
    public void printBill(){
        System.out.println("Hotel name : " + hotel.hotelName);
        System.out.println("Guest name : " + guestDetails.guestName);
        System.out.println("Final bill is : ₹" + finalBill);
    }
}

