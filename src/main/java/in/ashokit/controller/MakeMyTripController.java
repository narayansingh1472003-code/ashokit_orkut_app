package in.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.request.Passenger;
import in.ashokit.response.Ticket;
import in.ashokit.service.MakeMyTripService;

@Controller
public class MakeMyTripController {
	
	@Autowired
	private MakeMyTripService service;
	
	@GetMapping("/get-ticket")
	public String getTicket(@RequestParam Integer ticketNumber, Model model) { // here ticketByNumber object send to my UI by using Model attribute
		Ticket ticketByNumber = service.getTicketByNum(ticketNumber);
		model.addAttribute("ticket", ticketByNumber);
		return "ticket-form";
	}
	
	@GetMapping("/ticket")
	public String getTicketForm(Model model) {
		model.addAttribute("ticket", new Ticket());
		return "ticket-form";
	}
	
	
	// passenger data will come form that's why i use 
	@PostMapping("/book-ticket")
	public String bookTicket(@ModelAttribute("passenger") Passenger passenger,  Model model) {
		System.out.println(passenger);
		Ticket ticket = service.bookTicket(passenger);    //todo: service layer
		model.addAttribute("msg","Your Ticket Booked with Id :" + ticket.getTicketNumber());
			return "index";
	}
	
	@GetMapping("/") 
	public String loadForm(Model model) { // this method is just loading webPage
		model.addAttribute("passenger", new Passenger());
			return "index";
		
	}
	
	
	
}
