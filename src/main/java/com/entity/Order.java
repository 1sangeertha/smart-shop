//package com.entity;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class Order {
//    private int id;
//    private String nameOfBill;
//    private String address;
//    private double totalCost;
//    private List<OrderItem> orderItems;  // This is your list of order items
//
//    // Constructor
//    public Order() {
//        this.orderItems = new ArrayList<>();  // Initialize the list to avoid NullPointerException
//    }
//
//    // Getter and Setter methods
//    public int getId() {
//        return id;
//    }
//
//    public void setId(int id) {
//        this.id = id;
//    }
//
//    public String getNameOfBill() {
//        return nameOfBill;
//    }
//
//    public void setNameOfBill(String nameOfBill) {
//        this.nameOfBill = nameOfBill;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public double getTotalCost() {
//        return totalCost;
//    }
//
//    public void setTotalCost(double totalCost) {
//        this.totalCost = totalCost;
//    }
//
//    public List<OrderItem> getOrderItems() {
//        return orderItems;
//    }
//
//    public void setOrderItems(List<OrderItem> orderItems) {
//        this.orderItems = orderItems;
//    }
//
//    // Method to add an order item
//    public void addOrderItem(OrderItem item) {
//        this.orderItems.add(item);  // Now safe to call because orderItems is initialized
//    }
//}



 package com.entity;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Order {
    private int id;
    private String nameOfBill;
    private String address;
    private double totalCost;
    private List<OrderItem> orderItems;  // This is your list of order items
    private Date orderDate;  // Add the orderDate field

    // Constructor
    public Order() {
        this.orderItems = new ArrayList<>();  // Initialize the list to avoid NullPointerException
    }

    // Getter and Setter methods
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNameOfBill() {
        return nameOfBill;
    }

    public void setNameOfBill(String nameOfBill) {
        this.nameOfBill = nameOfBill;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(double totalCost) {
        this.totalCost = totalCost;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    // Method to add an order item
    public void addOrderItem(OrderItem item) {
        this.orderItems.add(item);  // Now safe to call because orderItems is initialized
    }

    // Override toString method for better debugging
    @Override
    public String toString() {
        return "Order{id=" + id +
               ", nameOfBill='" + nameOfBill + '\'' +
               ", address='" + address + '\'' +
               ", totalCost=" + totalCost +
               ", orderItems=" + orderItems +
               ", orderDate=" + orderDate + '}';
    }
}
