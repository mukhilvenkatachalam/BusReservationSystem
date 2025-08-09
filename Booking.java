package  BusResv;
import java.util.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;

class Booking{
    String passengerName;
    int BusNo;
    Date date;
    Booking(){
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter Your Name : ");
        passengerName = sc.next();
		System.out.println("Enter Bus No : ");
        BusNo = sc.nextInt();
		System.out.println("Enter Date dd-mm-yy: ");
		String dateInput = sc.next();
		SimpleDateFormat dateformat = new SimpleDateFormat("dd-MM-yyyy");
		try{
			date = dateformat.parse(dateInput);
		} catch(ParseException e){
			e.printStackTrace();
		}
    }
	public Boolean isAvailable(ArrayList<Booking> bookings,ArrayList<Bus> buses){
		int capacity=0;
		for(Bus bus : buses){
			if(bus.getBusNo() == BusNo)
				capacity = bus.getCapacity();
		}
		int booked=0;
		for(Booking b : bookings){
			if(b.BusNo == BusNo && b.date.equals(date)){
				booked++;
			}
		}
		return booked<capacity;
	}
}