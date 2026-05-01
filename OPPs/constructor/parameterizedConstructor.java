class Product{

    String productName;
    int price;
    int quantity;

    Product(String productName, int price, int quantity){

        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public void display(){
        System.out.println("product name :" + productName);
        System.out.println("The price is :" + price);
        System.out.println("Thje quntity of the product is :" + quantity);
    }

    // make purchase

    public void byProduct(int amount){
        if(quantity > amount){
            quantity = quantity - amount;
            System.out.println("The " + amount + "item(s) purchase make successful");
        }else{
            System.out.println("Out of stock !");
        }
    }

}

class Customer{
    String customerName;

    Customer(String customerName){
        this.customerName = customerName;
    }

    public void buy(Product p, int quantity){
        System.out.println(customerName + " is trying to buy product ..............!");
        p.byProduct(quantity);

    }
}

public class parameterizedConstructor {

    public static void main(String[] args) {
        Product p1 = new Product("laptop", 50000, 10);
        Product p2 = new Product("MobilePhone", 30000, 15);
        Product p3 = new Product("Headphones", 3000, 20);

        p2.display();
        System.out.println(".----------------------");

        Customer c1 = new Customer("vaishnavi");
        c1.buy(p2, 3);

        System.out.println(".----------------------");
        p2.display();
        System.out.println(".----------------------");

        Customer c2 = new Customer("Pratiksha");
        c2.buy(p2,5);
        System.out.println("-------------------------");

        p2.display();


    }
    
}
