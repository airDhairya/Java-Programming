package Hotel.Services;
public class DiscountService implements Discountable{
    @Override
    public double applyDiscount(double amount, double discount) {
        if(amount > 5000){
            amount *= (1-discount);
        }
        return amount;
    }
}
