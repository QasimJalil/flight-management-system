import java.io.IOException;
import java.util.ArrayList;

public class MainClass {

	public static String  seats[] = {
			"1A",
			"6A",
			"11A"
	};
	public static String flightdetails[] = {
			"08/03/2023,06:20,11:57,05:37,7021.04,179,HND, Tokyo,SYD,Sydney,TS4977,Easyplane", 
			"27/03/2023,18:23,03:44,09:21,11687.85,10,SYD,Sydney,HND,Tokyo,ST4138,Eastair"                     //not printing this as of yet , but will print and provide full detail when working with group members
	};

	public static  ArrayList<ArrayList<String>> Passengers;

	public static void main(String[] args) throws InterruptedException, IOException {

		Passengers = new ArrayList<ArrayList<String>>();      //main arraylist with all passengers.



		for (int i = 0; i < seats.length; i++) {

			PassengerGUI passengerscreen = new PassengerGUI();
			passengerscreen.setVisible(true);

			while(!passengerscreen.Done)
			{	
				System.out.println(".");                              //tried to find alternate to not print "." , could not find.
			}

			Passengers.add(PassengerGUI.Passenger);
			passengerscreen.dispose();
			System.out.println("Passenger has Entered the Details");

			//Booking.get(1000).getPassengers.add


			
		}


//		System.out.println(Passengers.size());
		
		System.out.println();
		for (ArrayList<String> sublist : Passengers) {

			//			System.out.println(sublist.size());
			//System.out.println("-------------------");
			
			for (String item : sublist) {
				System.out.print(item + " ");
			}
			System.out.println("\n-------------------");
		}
		System.out.println();
		//		System.out.println(PassengerGUI.Passenger);
		System.out.println();
		System.out.println("Flight details are"); 
		for (int i = 0 ; i < flightdetails.length ; i++)
		{
			System.out.println(flightdetails[i]);
		}
		
		
		WritetoFile.Writingtofile();
		System.exit(0);

	}


}



