package bg.uevarna.vpj.fixdesk;

public class ServiceTicket {

    private int id;
    private int customerId;
    private String device;
    private String issue;
    private String status;
    private double price;

    public ServiceTicket(int customerId, String device, String issue, String status, double price) {
        this.customerId = customerId;
        this.device = device;
        this.issue = issue;
        this.status = status;
        this.price = price;
    }

    public ServiceTicket(int id, int customerId, String device, String issue, String status, double price) {
        this.id = id;
        this.customerId = customerId;
        this.device = device;
        this.issue = issue;
        this.status = status;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getDevice() {
        return device;
    }

    public String getIssue() {
        return issue;
    }

    public String getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return device + " (" + status + ")";
    }
}
