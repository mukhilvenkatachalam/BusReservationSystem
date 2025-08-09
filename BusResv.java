package  BusResv;
import java.util.*;

class BusResv{
    public static void main(String[] args){
        ArrayList<Bus> buses = new ArrayList<>();
        ArrayList<Booking> bookings = new ArrayList<>();
        buses.add(new Bus(1,true,4));
        buses.add(new Bus(2,false,5));
        buses.add(new Bus(3,true,10));
        for(Bus b : buses){
            b.displayInfo();
        }

        Scanner sc = new Scanner(System.in);
        int input = 1;
        while(input==1){
            System.out.println("Enter 1 to book tickets... Enter 2 to exit");
            input = sc.nextInt();
            if(input == 1){
                Booking booking = new Booking();
				if(booking.isAvailable(bookings,buses)){
					bookings.add(booking);
					System.out.println("Your Booking is Confirmed.");
				}
				else{
					System.out.println("Sorry. Bus is full. Try another Bus.");
				}
            }
        }
    }
}