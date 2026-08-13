import java.time.LocalDateTime;
import java.util.ArrayList;

public class Order {

    ArrayList<OrderItem> orderItems;
    int total;
    String customerName;
    String phone;
    String pickupType;
    String address;
    LocalDateTime orderTime;

    public Order(
            ArrayList<OrderItem> orderItems,
            int total,
            String customerName,
            String phone,
            String pickupType,
            String address,
            LocalDateTime orderTime) {

        this.orderItems = orderItems;
        this.total = total;
        this.customerName = customerName;
        this.phone = phone;
        this.pickupType = pickupType;
        this.address = address;
        this.orderTime = orderTime;
    }
}