
package bean;


public class Order {
    
private Long id;
    private Long userId;
    // You can have a List<Product> for ordered products
    private double totalPrice;    

    public Order(Long id, Long userId, double totalPrice) {
        this.id = id;
        this.userId = userId;
        this.totalPrice = totalPrice;
    }
    
    
}
