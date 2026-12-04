// OCP Practice Exercise — starter code. Refactor this so adding a new
// customer tier never requires editing DiscountCalculator again.
// See README.md in this folder for the full task and requirements.

interface DiscountPolicy{
    double apply(double amount);
}

class RegularCustomerDiscount implements DiscountPolicy{
    public double apply(double amount){
        return 0.0;
    }
}

class PremiumCustomerDiscount implements DiscountPolicy{
    public double apply(double amount){
        return 0.10;
    }
}

class VipCustomerDiscount implements DiscountPolicy{
    public double apply(double amount){
        return 0.20;
    }
}

class StudentCustomerDiscount implements DiscountPolicy{
    public double apply(double amount){
        return 0.15;
    }
}

class PricingService{

    private final DiscountPolicy discountPolicy;

    public PricingService(DiscountPolicy discountPolicy){
        this.discountPolicy = discountPolicy;
    }

    public double price(double amount){
        return amount - (amount * discountPolicy.apply(amount));
    }
}


public class Starter {
    public static void main(String[] args) {
        double amount = 200.0;

        System.out.println(new PricingService(new RegularCustomerDiscount()).price(amount));
        System.out.println(new PricingService(new PremiumCustomerDiscount()).price(amount));
        System.out.println(new PricingService(new VipCustomerDiscount()).price(amount));
        System.out.println(new PricingService(new StudentCustomerDiscount()).price(amount));

        // Marketing just asked for a "student" tier at 15% off.
        // Can you add it without touching DiscountCalculator?
    }
}
