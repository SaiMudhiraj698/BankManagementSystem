package model;
public class Customer {
    private  static long i=0;
    private long customerId = 0;
    private String name;
    private String address;
    private String phone;
    public final static String branch="New Vidyanagar";
    public Customer(String name, String address, String phone) {
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.customerId = Customer.i++;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
