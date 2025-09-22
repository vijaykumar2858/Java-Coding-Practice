// 27. Write a Java program to create a class called "CustomerOrder" with attributes for order ID, customer, and order date. Create a subclass "OnlineOrder" that adds attributes for delivery address and tracking number. Implement methods to calculate delivery time based on the address and update the tracking status.

import java.time.LocalDate;

class CustomerOrder {
       private String orderId;
       private LocalDate date;
       private String customerName;

       public String getOrderId() {
              return orderId;
       }

       public CustomerOrder(String orderId, String customerName, LocalDate date) {
              this.customerName = customerName;
              this.date = date;
              this.orderId = orderId;
       }

       public void OrderDetails() {
              System.out.println("Order Id: " + orderId);
              System.out.println("Order date: " + date);
              System.out.println("Customer name: " + customerName);
       }
}

class OnlineOrder extends CustomerOrder {
       private String deliveryAddress;
       private String trackingNumber;

       public String getDeliveryAddress() {
              return deliveryAddress;
       }

       public String getTrackingNumber() {
              return trackingNumber;
       }

       public OnlineOrder(String orderId, String customerName, LocalDate date, String deliveryAddress,
                     String trackingNuber) {
              super(orderId, customerName, date);
              this.deliveryAddress = deliveryAddress;
              this.trackingNumber = trackingNuber;
       }

       public void OnlineOrderDetails() {
              super.OrderDetails();
              System.out.println("Order delivery Address: " + deliveryAddress);
              System.out.println("Order Tracking number: " + trackingNumber);
       }

       // Method to calculate delivery time based on the address (dummy logic for demonstration)
       public int calculateDeliveryTime() {
              // Dummy logic: Assuming delivery time is based on the length of the address string
              return deliveryAddress.length() % 10 + 1; // Just a placeholder logic
       }

       // Method to update the tracking status (dummy logic for demonstration)
       public void updateTrackingStatus(String newStatus) {
              // Dummy logic: Print the updated tracking status
              System.out.println("Tracking Number: " + trackingNumber + " - Status: " + newStatus);
       }

}

public class TwentySeven {
       public static void main(String[] args) {
              OnlineOrder order = new OnlineOrder("ABC123", "Vijay", LocalDate.now(), "Kaithal", "ABC123");
              OnlineOrder order2 = new OnlineOrder("PQR45", "Nitish", LocalDate.now(), "Bahadurgarh", "PQR45");

              order.OnlineOrderDetails();
              System.out.println();
              order2.OnlineOrderDetails();
              System.out.println();

              System.out.println("Delivery time of order : " + order.getOrderId());
              System.out.println(order.calculateDeliveryTime() + " minutes");
              System.out.println();
              System.out.println("Delivery time of order : " + order2.getOrderId());
              System.out.println(order.calculateDeliveryTime() + " minutes");
              System.out.println();

              order.updateTrackingStatus("In Transit");
              System.out.println();
              order2.updateTrackingStatus("In Transit");
       }
}
