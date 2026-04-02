package Hotel.Core;
import Hotel.Services.*;
public class GuestBill extends Bill{
    public GuestBill(String guestName, double roomCharge, double foodCharge, double serviceCharge){
        super(guestName, roomCharge, foodCharge, serviceCharge);
    }
    public void generateFinalBill(){
        DiscountService discountService = new DiscountService();
        double totalBill = calculateBill();
        double finalBill = discountService.applyDiscount(totalBill);

        if(totalBill > 5000){
            System.out.println("Discount applied");
        } else {
            System.out.println("Discount not applicable");
        }
        System.out.println("Original bill is : ₹" + totalBill);
        System.out.println("The final bill after applying discount is : ₹" + finalBill);
    }
}

