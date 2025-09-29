package vku.project.dto;

public class OrderProductResponse {
    private int orderId;
    private String productName;
    private String account;
    private int total;
    private int quantity;
    private String address;
    private String phone;

    public OrderProductResponse(int orderId, String productName, String account,
                                int total, int quantity, String address, String phone) {
        this.orderId = orderId;
        this.productName = productName;
        this.account = account;
        this.total = total;
        this.quantity = quantity;
        this.address = address;
        this.phone = phone;
    }

    // Getter Setter
    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public String getAccount() { return account; }
    public void setAccount(String account) { this.account = account; }

    public int getTotal() { return total; }
    public void setTotal(int total) { this.total = total; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
