package in.ashokit.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;

@Service
public class MakeMyTripServiceImpl implements MakeMyTripService {

    // IRCTC app ka base URL — IRCTC app port 8080 pe chal rahi hai
    private final WebClient irctcClient = WebClient.create("http://localhost:8080");

    @Override
    public Ticket bookTicket(Passenger passenger) {
        // IRCTC ke /ticket endpoint pe POST call
        return irctcClient.post()
                .uri("/ticket")                              // http://localhost:8080/ticket
                .contentType(MediaType.APPLICATION_JSON)    // request JSON hai
                .bodyValue(passenger)                       // passenger → JSON body
                .retrieve()                                 // response lo
                .bodyToMono(Ticket.class)                   // JSON → Ticket object
                .block();                                   // wait karke result do
    }

    @Override
    public Ticket getTicketByNum(Integer ticketNumber) {
        // IRCTC ke /ticket/{ticketNum} endpoint pe GET call
        return irctcClient.get()
                .uri("/ticket/{ticketNum}", ticketNumber)  // {ticketNum} = ticketNumber value
                .retrieve()
                .bodyToMono(Ticket.class)
                .block();
    }


	
}