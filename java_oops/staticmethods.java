package java_oops;
import java.util.*;
public class staticmethods {
	private static int totalseats = 20;
	staticmethods (){
		System.out.println("Current Seat Availability : "+totalseats);
	}
	public static void bookTicket(int nooftickets) {
		if(nooftickets <= totalseats) {
			System.out.println("No of tickets booked : "+nooftickets);
			totalseats -= nooftickets;
			System.out.println("Current Seat Availability : "+totalseats);
		}
		else {
			System.out.println("Seat Limit Exceed");
		}
	}
	public static void main(String[] args) {
		System.out.println("Screen Ticket Availability Status : ");
		staticmethods  s1 = new staticmethods ();
		s1.bookTicket(4);
		staticmethods  s2 = new staticmethods ();
		s2.bookTicket(5);
	}

}