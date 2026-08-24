import java.util.Date;

public class Order {
    private Integer ID;
    private Date moment;
    private OrderStatus status;

    public Order() {
    }

    public Order(Integer ID, Date moment, OrderStatus status) {
        this.ID = ID;
        this.status = status;
        this.moment = moment;
    }

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Date getMoment() {
        return moment;
    }

    public void setMoment(Date moment) {
        this.moment = moment;
    }

    public String toString() {
        return "Order -> ID: " + getID() + ", Moment: " + getMoment() + ", Status: " + getStatus();
    }
}
