package DBPkg;

public class ProductVO {
    private String product_id;
    private String name;
    private int price;
    private double weight;
    
    // [중요] 에러 해결을 위해 Date -> String으로 변경했습니다.
    private String received_at; 
    
    // 조회 화면(Work 5-2)을 위해 필요한 변수들도 미리 추가해 둡니다.
    private String tracking_no; // 송장번호
    private int quantity;       // 수량
    private int total_price;    // 합계금액
    private String status;      // 배송상태

    // Getter & Setter
    public String getProduct_id() { return product_id; }
    public void setProduct_id(String product_id) { this.product_id = product_id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public int getPrice() { return price; }
    public void setPrice(int price) { this.price = price; }
    
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    
    public String getReceived_at() { return received_at; }
    public void setReceived_at(String received_at) { this.received_at = received_at; }
    
    // 추가 변수 Getter/Setter
    public String getTracking_no() { return tracking_no; }
    public void setTracking_no(String tracking_no) { this.tracking_no = tracking_no; }
    
    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    
    public int getTotal_price() { return total_price; }
    public void setTotal_price(int total_price) { this.total_price = total_price; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}