package in.ashokit.response;

public class Ticket {

private Integer ticketNumber;
private String name;
private String cost;
private String from;
private String to;
private String doj;
private String status;


public Integer getTicketNumber() {
	return ticketNumber;
}
public void setTicketNumber(Integer ticketNumber) {
	this.ticketNumber = ticketNumber;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCost() {
	return cost;
}
public void setCost(String cost) {
	this.cost = cost;
}
public String getFrom() {
	return from;
}
public void setFrom(String from) {
	this.from = from;
}
public String getTo() {
	return to;
}
public void setTo(String to) {
	this.to = to;
}
public String getDoj() {
	return doj;
}
public void setDoj(String doj) {
	this.doj = doj;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}

@Override
public String toString() {
	return "Ticket [ticketNumber=" + ticketNumber + ", name=" + name + ", cost=" + cost + ", from=" + from + ", to="
			+ to + ", doj=" + doj + ", status=" + status + "]";
}


}
