package airline.model;
public abstract class Person {
    private String  name;
    private Address address;
    private String  email;
    private String  phone;
    private Account account;
    protected Person(String name, Address address,
                     String email, String phone, Account account) {
        this.name    = name;
        this.address = address;
        this.email   = email;
        this.phone   = phone;
        this.account = account;
    }

    public abstract String getRole();
    public String  getName()    { return name; }
    public Address getAddress() { return address; }
    public String  getEmail()   { return email; }
    public String  getPhone()   { return phone; }
    public Account getAccount() { return account; }

    @Override
    public String toString() {
        return getRole() + "{name='" + name + "', email='" + email + "'}";
    }
}
