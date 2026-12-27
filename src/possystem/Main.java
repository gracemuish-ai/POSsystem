
package possystem;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Product P1=new Product(1,"Coca Cola", 60, 20);
        System.out.println("Product id=" +P1.id);
        System.out.println("Product name=" +P1.name);
        System.out.println("Product price: ksh=" +P1.price);
        System.out.println("Product stock=" +P1.stock);
          System.out.println();

    Product P2=new Product(2,"Bread", 70, 15);
        System.out.println("Product id=" +P2.id);
        System.out.println("Product name=" +P2.name);
        System.out.println("Product price: ksh=" +P2.price);
        System.out.println("Product stock=" +P2.stock);
          System.out.println();
        
        
  Product P3=new Product(3,"Milk", 65, 10);
        System.out.println("Product id=" +P3.id);
        System.out.println("Product name=" +P3.name);
        System.out.println("Product price: ksh=" +P3.price);
        System.out.println("Product stock=" +P3.stock);  
          System.out.println();

   
   
  
    
    cart c = new cart();
    
System.out.print("Enter quantity of Coca Cola (Stock: " + P1.stock + "): ");
int quantity1 = input.nextInt();

System.out.print("Enter quantity of Bread (Stock: " + P2.stock + "): ");
int quantity2 = input.nextInt();

System.out.print("Enter quantity of Milk (Stock: " + P3.stock + "): ");
int quantity3 = input.nextInt();

if (quantity1 > P1.stock || quantity2 > P2.stock || quantity3 > P3.stock
        || quantity1 < 0 || quantity2 < 0 || quantity3 < 0) {

    System.out.println("Invalid quantity or insufficient stock!");
    return;
}

c.addItem(new Cartitem(P1, quantity1));
c.addItem(new Cartitem(P2, quantity2));
c.addItem(new Cartitem(P3, quantity3));



System.out.println();
System.out.println("TOTAL CART");

double total = c.getTotal();

System.out.println("Total: KSh " + total);

System.out.print("Enter amount paid: KSh ");
double paid = input.nextDouble();

if (paid >= total) {
    double change = paid - total;

    P1.stock = P1.stock - quantity1;
    P2.stock = P2.stock - quantity2;
    P3.stock = P3.stock - quantity3;

    System.out.println("Amount paid: KSh " + paid);
    System.out.println("Change: KSh " + change);
    System.out.println("Thank you for shopping!");
    
    System.out.println();
System.out.println("================================");
System.out.println("          SHOP RECEIPT");
System.out.println("================================");

System.out.println("Product       Qty       Subtotal");
System.out.println("--------------------------------");

System.out.println("Coca Cola     " + quantity1 + "         KSh " + (P1.price * quantity1));
System.out.println("Bread         " + quantity2 + "         KSh " + (P2.price * quantity2));
System.out.println("Milk          " + quantity3 + "         KSh " + (P3.price * quantity3));

System.out.println("--------------------------------");
System.out.println("TOTAL:        KSh " + total);
System.out.println("PAID:         KSh " + paid);
System.out.println("CHANGE:       KSh " + change);
System.out.println("================================");
System.out.println("       THANK YOU!");
System.out.println("================================");

    System.out.println();
    System.out.println("UPDATED STOCK");
    System.out.println("Coca Cola stock: " + P1.stock);
    System.out.println("Bread stock: " + P2.stock);
    System.out.println("Milk stock: " + P3.stock);
}
}
   
}

