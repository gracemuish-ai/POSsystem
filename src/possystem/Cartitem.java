
package possystem;


public class Cartitem {
    Product product;
    int quantity;
    
     public Cartitem(Product product,int quantity ){
         this.product=product;
         this.quantity=quantity;
     }
     public double getSubtotal(){
         return product.price*quantity;
     }
     
}
