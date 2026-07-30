import java.time.LocalDate;
import java.time.Period;
import java.util.Date;
import java.util.Random;

public class Calculations {

	public static void getAge() {
		Date dob = PassengerGUI.dateChooser.getDate();
		if (dob != null) {
			LocalDate dobLocalDate = LocalDate.ofInstant(dob.toInstant(), PassengerGUI.dateChooser.getCalendar().getTimeZone().toZoneId());
			LocalDate currentDate = LocalDate.now();
			PassengerGUI.age = Period.between(dobLocalDate, currentDate).getYears();
			//				JOptionPane.showMessageDialog(null, "Ur age is " + age);         //uses todays date and uses your date of birth and calculates
			                                                                                 // difference to give you your age in years.
		}
	}

	public static void TicketGenerator()
	{
		Random ticketgen = new Random();
		int length = 8;
		for (int i=0 ; i< MainClass.seats.length ;i++)
		{
			PassengerGUI.TicketNumber = ticketgen.nextInt(90000000)+(10000000);       //generates 8 digit random ticket for each passenger.
		}
	}
	
	///////////////////////////////////////////
	
	public static void totalseatsavailable()
	{
		int remainingseats = MainClass.Passengers.size() - MainClass.seats.length;          //not applicable for now.
		System.out.println(remainingseats);
	}
}
