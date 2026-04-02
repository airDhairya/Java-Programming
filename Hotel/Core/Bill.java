package Hotel.Core;
abstract public class Bill{
    String guestName;
    double roomCharge;
    double foodCharge;
    double serviceCharge;

    Bill(String guestName, double roomCharge, double foodCharge, double serviceCharge){
        this.guestName = guestName;
        this.roomCharge = roomCharge;
        this.foodCharge = foodCharge;
        this.serviceCharge = serviceCharge;
    }

    public double calculateBill(){
        return roomCharge + foodCharge + serviceCharge;
    }
    abstract void generateFinalBill();
}