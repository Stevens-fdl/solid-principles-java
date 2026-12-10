interface DiscountPolicy {
    public double calculateDiscount(double amount);
}

interface PaymentMethod {
    void process(double amount);
}

interface RefundablePayment {
    void refund(double amount);
}

interface OrderRepository {
    void save(String order);
}

interface NotificationService {
    void sendNotification();
}

interface Logger {
    void log();
}


class CouponDiscount implements DiscountPolicy {
    private double coupon;
    public CouponDiscount(double coupon){
        this.coupon = coupon;
    }

    public double calculateDiscount (double amount) {
        if (amount > 1000) {
            return amount * coupon;
        }
        return 0;
    }
}

class PercentageDiscount implements DiscountPolicy {
    private double percentage;
    public PercentageDiscount(double percentage){
        this.percentage = percentage;
    }

    public double calculateDiscount (double amount) {
        if (amount > 1000) {
            return amount * percentage;
        }
        return 0;
    }
}


class RefundService {
    public void refund(RefundablePayment paymentType, double amount) {
        paymentType.refund(amount);
    }
}




class CreditCard implements PaymentMethod, RefundablePayment {
    public void process(double amount){
        System.out.println("Processing credit card");
    }
    
    public void refund(double amount) {
        System.out.println("Refund processed");    
    }
}

class Paypal implements PaymentMethod, RefundablePayment {
    public void process(double amount){
        System.out.println("Processing PayPal");
    }
    
    public void refund(double amount) {
        System.out.println("Refund processed");    
    }
}

class BankTransfer implements PaymentMethod {
    public void process(double amount){
        System.out.println("Processing bank transfer");
    }
}


class Database implements OrderRepository {
    public void save(String order) {
        System.out.println("Saving order to database");
    }
}





class EmailNotification implements NotificationService {
    private String email;
    
    public EmailNotification(String email){
        this.email = email;
    }
    
    public void sendNotification(){
        System.out.println("Sending email to " + email);
    }
}




class LoggingService implements Logger {
    public void log(){
        System.out.println("Logging transaction");
    }
}

class OrderService {
    private DiscountPolicy discountPolicy;
    private OrderRepository orderRepository;
    private NotificationService notification;
    private Logger logger;
    private double amount;
    private String order;
    
    public OrderService(DiscountPolicy discountPolicy,
                        OrderRepository orderRepository,
                        NotificationService notification,
                        Logger logger,
                        double amount,
                        String order){
        this.discountPolicy = discountPolicy;
        this.orderRepository = orderRepository;
        this.notification = notification;
        this.logger = logger;
        this.amount = amount;
        this.order = order;
    }
    
    void checkout(PaymentMethod payment) {
        // calculate discount
        double finalAmount = amount - discountPolicy.calculateDiscount(amount);
        // process payment
        payment.process(finalAmount);
        // save order
        orderRepository.save(order);
        // send email
        notification.sendNotification();
        // logging
        logger.log();
    }
}

class Main {
    public static void main(String[] args) {
        DiscountPolicy discountPolicy = new PercentageDiscount(0);
        OrderRepository orderRepository = new Database();
        NotificationService notification = new EmailNotification("example@gmail.com");
        Logger logger = new LoggingService();
        PaymentMethod payment = new CreditCard();
        double amount = 1200;
        String order_id = "1005461";
        
        OrderService order = new OrderService(discountPolicy, orderRepository, notification, logger, amount, order_id);
        order.checkout(payment);
    }
}