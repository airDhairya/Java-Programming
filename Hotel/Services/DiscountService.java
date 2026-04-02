package Hotel.Services;
public class DiscountService implements Discountable{
    @Override
    public double applyDiscount(double amount) {
        if(amount > 5000){
            amount *= 0.85;
        }
        return amount;
    }
}
