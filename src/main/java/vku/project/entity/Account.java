package vku.project.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;


import javax.persistence.*;
import java.util.Date;
import java.util.List;
import java.util.Set;

@Entity
public class Account {
    @Id
    private String account;
    private Date dateCreate;
    @JsonIgnore
    private String password;
    @OneToOne
    @JoinColumn(name = "customer_id")
    @JsonIgnoreProperties({"account", "hibernateLazyInitializer", "handler"})
    private Customers customer;   // 👉 giữ đúng 1 field duy nhất

    @OneToMany(mappedBy = "account", fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<Orders> orders;

    @OneToMany(mappedBy = "account")
    @JsonIgnore
    private List<Product> products;

    public Account() {}

    public Account(String account, String password, Date dateCreate, Customers customer) {
        this.account = account;
        this.password = password;
        this.dateCreate = dateCreate;
        this.customer = customer;
    }

    // ✅ chỉ giữ 1 getter/setter cho customer
    public Customers getCustomer() {
        return customer;
    }

    public void setCustomer(Customers customer) {
        this.customer = customer;
    }

    public Set<Orders> getOrders() {
        return orders;
    }

    public void setOrders(Set<Orders> orders) {
        this.orders = orders;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public String getAccount() {
        return account;
    }

    public void setAccount(String account) {
        this.account = account;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getDateCreate() {
        return dateCreate;
    }

    public void setDateCreate(Date dateCreate) {
        this.dateCreate = dateCreate;
    }
}
