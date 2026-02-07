public class Main {

    public static void main(String[] args) {

        // SRP
        Order order = new Order("Laptop", 2, 500);
        PriceCalculator priceCalculator = new PriceCalculator();
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        OrderNotificationService orderNotificationService = new OrderNotificationService();

        System.out.println("Total price: " + priceCalculator.calculateTotalPrice(order));
        paymentProcessor.processPayment("VISA");
        orderNotificationService.sendConfirmationEmail("user@email.com");

        System.out.println("------------");

        // OCP
        Employee employee = new Employee("Akerke", 1000);
        SalaryCalculator salaryCalculator = new PermanentSalaryCalculator();
        System.out.println("Salary: " + salaryCalculator.calculate(employee));

        System.out.println("------------");

        //ISP
        Printer printer = new BasicPrinter();
        printer.print("Hello ISP");

        AllInOnePrinter allInOne = new AllInOnePrinter();
        allInOne.print("Document");
        allInOne.scan("Document");
        allInOne.fax("Document");

        System.out.println("------------");

        //DIP
        MessageSender sender = new EmailSender();
        NotificationService notificationService = new NotificationService(sender);
        notificationService.sendNotification("Hello DIP");
    }
}

/*SRP*/

class Order {
    private String productName;
    private int quantity;
    private double price;

    public Order(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}

class PriceCalculator {
    public double calculateTotalPrice(Order order) {
        return order.getQuantity() * order.getPrice() * 0.9;
    }
}

class PaymentProcessor {
    public void processPayment(String paymentDetails) {
        System.out.println("Payment processed using: " + paymentDetails);
    }
}

class OrderNotificationService {
    public void sendConfirmationEmail(String email) {
        System.out.println("Confirmation email sent to: " + email);
    }
}

/* OCP */

class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}

interface SalaryCalculator {
    double calculate(Employee employee);
}

class PermanentSalaryCalculator implements SalaryCalculator {
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 1.2;
    }
}

class ContractSalaryCalculator implements SalaryCalculator {
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 1.1;
    }
}

class InternSalaryCalculator implements SalaryCalculator {
    public double calculate(Employee employee) {
        return employee.getBaseSalary() * 0.8;
    }
}

/* ISP */

interface Printer {
    void print(String content);
}

interface Scanner {
    void scan(String content);
}

interface Fax {
    void fax(String content);
}

class AllInOnePrinter implements Printer, Scanner, Fax {
    public void print(String content) {
        System.out.println("Printing: " + content);
    }

    public void scan(String content) {
        System.out.println("Scanning: " + content);
    }

    public void fax(String content) {
        System.out.println("Faxing: " + content);
    }
}

class BasicPrinter implements Printer {
    public void print(String content) {
        System.out.println("Printing: " + content);
    }
}

/* DIP */

interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsSender implements MessageSender {
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class NotificationService {
    private MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message) {
        sender.send(message);
    }
}
