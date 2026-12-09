package bg.uevarna.vpj.fixdesk;

public class Customer {

    private int id;
    private String fullName;
    private String company;
    private String phone;
    private String email;

    public Customer() {
    }

    public Customer(int id, String fullName, String company, String phone, String email) {
        this.id = id;
        this.fullName = fullName;
        this.company = company;
        this.phone = phone;
        this.email = email;
    }

    public Customer(String fullName, String company, String phone, String email) {
        this.fullName = fullName;
        this.company = company;
        this.phone = phone;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getCompany() {
        return company;
    }

    public String getPhone() {
        return phone;
    }

    public String getEmail() {
        return email;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        if (company != null && !company.isBlank()) {
            return fullName + "(" + company + ")";
        }
        return fullName;
    }
}
