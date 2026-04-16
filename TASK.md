### Imagine you're creating a flexible payment processing system for a modern store. Every payment goes through a processing step, but the details of this process are unique to each payment method.

#### - You need to create an abstract Payment class with a single abstract void process() method to represent this processing step.

#### - Then implement two specific payment methods: a CashPayment class (for cash) and an OnlinePayment class (for online payments). Both classes should extend Payment and each implement the process() method differently: let CashPayment display "Cash Payment" and OnlinePayment display "Online Payment."

#### - To demonstrate the power of your system, in the main method, create an array capable of storing Payment objects. Add one CashPayment and one OnlinePayment instance to this array. Then, loop through the entire array and call the process() method for each payment. You should see both messages on the screen, confirming the successful processing of each payment type.

```java
public class PaymentLauncherApp {
    public static void main(String[] args) {
        // Create an array of the Payment base type: you can store any of its descendants
        Payment[] payments = new Payment[] {
                new CashPayment(), // cash payment instance
                new OnlinePayment() // online payment instance
        };

        // Polymorphic call: each object will call its own process() implementation
        for (Payment payment : payments) {
            payment.process();
        }
    }
}
```
