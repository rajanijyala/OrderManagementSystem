import java.util.Scanner;

class Customer{
    private int customerId;
    private String customerName;
    private String mobileNumber;

    public Customer(int customerId, String customerName, String mobileNumber){
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
    }
    public void displayCustomer(){
        System.out.println("Customer Details:\n"+this.customerId + " " + this.customerName + " " + this.mobileNumber);
    }
}

class FoodItem{
    private int itemId;
    private String itemName;
    private double price;
    public FoodItem(int itemId,String itemName, double price){
        this.itemId=itemId;
        this.itemName=itemName;
        this.price=price;
    }
    public double getPrice(){
        return this.price;
    }
    public String getItemName(){
        return itemName;
    }
    public void displayItem(){
        System.out.println("ItemDetails:\n"+this.itemId + " " + this.itemName + " " + this.price);
    }
}

class Order{
    private int orderId;
    private Customer customer;
    private FoodItem[] item;
    private int itemCount;

    public Order(int orderId, Customer customer){
        this.orderId=orderId;
        this.customer=customer;
        this.item=new FoodItem[10]; // initially enpty Array for items 
        this.itemCount=0;  //initially
    }

    public void addItem(FoodItem item){
        this.item[itemCount]=item;
        itemCount++;
    }

    public double calculateBill(){
        double total=0;
        for(int i=0;i<itemCount;i++){
            total+=item[i].getPrice();
        }
        return total;
    }
    public void displayOrder(){
        System.out.println("Order Details:\n"+this.orderId + " ");
        customer.displayCustomer();
        System.out.println("Items:");
        System.out.println("Item Count:" + itemCount);

        for(int i=0;i<itemCount;i++){
            item[i].displayItem();
        }
        // System.out.println("Done");
    }
}

abstract class Discount{
    public abstract double applyDiscount(double billAmount);

}

class RegularCustomerDiscount extends Discount{
    public double applyDiscount(double billAmount){
        return billAmount*0.95;
    }
}

class PremiumCustomerDiscount extends Discount{
    public double applyDiscount(double billAmount){
        return billAmount*0.85;
    }
}

class OrderManagementSystem{
    public static void main(String[] args) {
        int x,custid=0, itemid=0, orderid=0,flag=1;
        Scanner scanner = new Scanner(System.in);
        Customer[] c = new Customer[50];
        FoodItem[] f = new FoodItem[10];
        Order[] o = new Order[50];
        Discount discount;

        // String name,mobile;
        do{
            System.out.println("Please Press:-");
            System.out.println("1. Enter New Customer");
            System.out.println("2. Enter New Food Item");
            System.out.println("3. Enter New Order");
            System.out.println("4. Get Bill");
            System.out.println("5. Get Customer Details");
            System.out.println("6. Get Food Item Details");
            System.out.println("7. Apply Discount");
            System.out.println("0. Exit");
            System.out.println("Enter Your Choice:");
            

            x=scanner.nextInt();
            switch(x){
                case 0:
                    System.out.println("Exiting...");
                    flag=0;
                    break;
                case 1:
                    scanner.nextLine();
                    System.out.println("Enter Customer Details:");
                    System.out.println("Enter Name:");
                    String name = scanner.nextLine();
                    System.out.println("Enter Mobile Number:");
                    String mobile = scanner.nextLine();
                    // scanner.nextLine();
                    c[custid]=new Customer(custid+1, name, mobile);
                    custid++;
                    System.out.println("New Customer's Details are Added\n");
                    // c[custid-1].displayCustomer();
                    
                    break;
                case 2:
                    scanner.nextLine();
                    System.out.println("Enter Item Details:");
                    System.out.println("Enter Item Name:");
                    String itemName = scanner.nextLine();
                    System.out.println("Enter Price:");
                    double price = scanner.nextDouble();
                    f[itemid] = new FoodItem(itemid+1,itemName,price);
                    itemid++;
                    System.out.println("New Item With itemId " + itemid + " addded to Menu\n");
                    break;
                case 3:
                    System.out.println("Enter Order Details:");
                    System.out.println("Enter Customer ID:");
                    custid=scanner.nextInt();
                    o[orderid] = new Order(orderid+1, c[custid-1]);
                    System.out.println("Enter Items ID:");
                    int addMore=0;
                    do{
                        itemid=scanner.nextInt();
                        o[orderid].addItem(f[itemid-1]);
                        System.out.println("Press 0 to add more, any other number to finish:");
                        addMore=scanner.nextInt();
                        if(addMore!=0) 
                            break;
                    }while(true);
                    orderid++;
                    System.out.println("Order Created For Customer: "+custid + "\n");
                    break;

                case 4:
                    System.out.println("\nTo Generate Bill, Please");
                    System.out.println("Enter Order ID: ");
                    orderid=scanner.nextInt();
                    // System.out.println("Generating Bill");
                    // System.out.println("\nOrder Details:\n");
                    o[orderid-1].displayOrder();
                    System.out.println("Total Bill:"+ o[orderid-1].calculateBill() + "\n");
                    break;
                case 5:
                    scanner.nextLine();
                    System.out.println("To Get Customer Details\n");
                    System.out.println("Enter Customer ID: ");
                    custid=scanner.nextInt();
                    c[custid-1].displayCustomer();
                    break;

                case 6:
                    System.out.println("To Get Food Item Details\n");
                    System.out.println("Enter Food Item ID: ");
                    itemid=scanner.nextInt();
                    f[itemid-1].displayItem();
                    break;
                
                case 7:
                    System.out.println("Select 1 For Regular Customer, 2 For Premium Customer:");
                    int choice = scanner.nextInt();
                    System.out.println("Bill Amount after Discount");
                    
                    switch(choice){
                        case 1:
                            discount = new RegularCustomerDiscount();
                            System.out.println(discount.applyDiscount(o[orderid-1].calculateBill()) + "\n");
                            break;
                        case 2:
                            discount = new PremiumCustomerDiscount();
                            System.out.println(discount.applyDiscount(o[orderid-1].calculateBill())+ "\n");
                            break;
                        default:
                            System.out.println("Invalid Choice");
                            break;
                    }
                    break;

                default:
                    System.out.println("Invalid Input, Restarting...");
                    break;
            }
        }while(flag==1);
        scanner.close();
    }
}

