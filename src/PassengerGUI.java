import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import com.jgoodies.forms.factories.DefaultComponentFactory;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JCheckBox;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import com.toedter.components.JLocaleChooser;
import com.toedter.calendar.JDateChooser;
import java.awt.Insets;
import java.awt.SystemColor;
import javax.swing.UIManager;

public class PassengerGUI extends JFrame {

	JPanel contentPane;
	ImageIcon image;
	JTextField Fname;
	JTextField Lname;
	static JDateChooser dateChooser;
	JTextField Nationality;
	JTextField TeleNumber;
	JTextField Email;
	JTextField PassNumber;
	JTextField Ccode;
	JButton Donebutton;
	JButton Weightbutton;
	JCheckBox checkboxMr;
	JCheckBox checkboxMrs;
	JCheckBox checkboxMs;
	JCheckBox chckbxYes;
	JCheckBox chckbxNo;
	JLabel imagelabel;
	JLabel lblNewLabel_3;
	JLabel lblNewLabel_4;
	final ButtonGroup Title = new ButtonGroup();
	final ButtonGroup Disability = new ButtonGroup();
	JButton verifybutton;
	static String fromdate;
	static int years;
	public static int age;
	public static int TicketNumber;
	public boolean Done = false;
	public boolean Done2 = false;
	JComboBox comboBoxbags;
	JComboBox comboBoxdept;
	JComboBox comboBoxarr;




	public	static ArrayList<String> Passenger;


	public PassengerGUI() {
		
		Passenger = new ArrayList<String>();
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 601, 779);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(0, 0, 0));
		contentPane.setBackground(Color.LIGHT_GRAY);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		Fname = new JTextField();
		Fname.setBounds(20, 323, 180, 20);
		contentPane.add(Fname);
		Fname.setColumns(10);

		JLabel lblNewLabel = new JLabel("Date of Birth (DD/MM/YYYY)");
		lblNewLabel.setForeground(new Color(128, 0, 128));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel.setBounds(20, 370, 170, 14);
		lblNewLabel.setBackground(new Color(0, 0, 0));
		contentPane.add(lblNewLabel);

		JLabel lblNewLabel_1 = new JLabel("First Name/Middle Name");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_1.setForeground(new Color(128, 0, 128));
		lblNewLabel_1.setBounds(20, 309, 154, 14);
		lblNewLabel_1.setBackground(new Color(128, 0, 128));
		contentPane.add(lblNewLabel_1);

		Lname = new JTextField();
		Lname.setBounds(328, 323, 180, 20);
		Lname.setColumns(10);
		contentPane.add(Lname);

		JLabel lblNewLabel_2 = new JLabel("Last Name");
		lblNewLabel_2.setForeground(new Color(128, 0, 128));
		lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_2.setBounds(328, 309, 154, 14);
		lblNewLabel_2.setBackground(Color.BLACK);
		contentPane.add(lblNewLabel_2);

		Nationality = new JTextField();
		Nationality.setBounds(328, 385, 180, 20);
		Nationality.setColumns(10);
		contentPane.add(Nationality);

		lblNewLabel_3 = new JLabel("Nationality");
		lblNewLabel_3.setForeground(new Color(128, 0, 128));
		lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_3.setBounds(328, 370, 154, 14);
		contentPane.add(lblNewLabel_3);

		TeleNumber = new JTextField();
		TeleNumber.setBounds(20, 539, 180, 23);
		TeleNumber.setColumns(10);
		contentPane.add(TeleNumber);

		JLabel lblNewLabel_2_1_1 = new JLabel("Telephone Number");
		lblNewLabel_2_1_1.setForeground(new Color(128, 0, 128));
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_2_1_1.setBounds(20, 527, 154, 14);
		lblNewLabel_2_1_1.setBackground(Color.BLACK);
		contentPane.add(lblNewLabel_2_1_1);

		Email = new JTextField();
		Email.setBounds(332, 540, 176, 20);
		Email.setColumns(10);
		contentPane.add(Email);

		JLabel lblNewLabel_2_1_2 = new JLabel("Email");
		lblNewLabel_2_1_2.setForeground(new Color(128, 0, 128));
		lblNewLabel_2_1_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_2_1_2.setBounds(332, 527, 59, 14);
		lblNewLabel_2_1_2.setBackground(Color.BLACK);
		contentPane.add(lblNewLabel_2_1_2);

		PassNumber = new JTextField();
		PassNumber.setBounds(20, 595, 180, 20);
		PassNumber.setColumns(10);
		contentPane.add(PassNumber);

		Ccode = new JTextField();
		Ccode.setBounds(332, 595, 176, 20);
		Ccode.setColumns(10);
		contentPane.add(Ccode);

		JLabel lblNewLabel_2_1_2_1 = new JLabel("Passport Number");
		lblNewLabel_2_1_2_1.setForeground(new Color(128, 0, 128));
		lblNewLabel_2_1_2_1.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_2_1_2_1.setBounds(20, 582, 154, 14);
		lblNewLabel_2_1_2_1.setBackground(Color.BLACK);
		contentPane.add(lblNewLabel_2_1_2_1);

		JLabel lblNewLabel_2_1_2_2 = new JLabel("Country Code");
		lblNewLabel_2_1_2_2.setForeground(new Color(128, 0, 128));
		lblNewLabel_2_1_2_2.setFont(new Font("Tahoma", Font.BOLD, 11));
		lblNewLabel_2_1_2_2.setBounds(332, 582, 176, 14);
		lblNewLabel_2_1_2_2.setBackground(Color.BLACK);
		contentPane.add(lblNewLabel_2_1_2_2);

		Donebutton = new JButton("Done!");
		Donebutton.setForeground(new Color(128, 0, 128));
		Donebutton.setBounds(62, 678, 89, 31);
		Donebutton.setBackground(new Color(128, 0, 255));
		contentPane.add(Donebutton);


		JLabel PASSENGERTITLE = new JLabel("Passenger Details");
		PASSENGERTITLE.setForeground(new Color(128, 0, 128));
		PASSENGERTITLE.setBackground(new Color(138, 43, 226));
		PASSENGERTITLE.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 16));
		PASSENGERTITLE.setBounds(406, 264, 131, 20);
		contentPane.add(PASSENGERTITLE);

		lblNewLabel_4 = new JLabel("Title");
		lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_4.setBounds(10, 244, 70, 23);
		contentPane.add(lblNewLabel_4);

		checkboxMr = new JCheckBox("Mr");
		Title.add(checkboxMr);
		checkboxMr.setFont(new Font("Tahoma", Font.BOLD, 12));
		checkboxMr.setBounds(28, 264, 52, 20);
		contentPane.add(checkboxMr);

		checkboxMrs = new JCheckBox("Mrs");
		Title.add(checkboxMrs);
		checkboxMrs.setFont(new Font("Tahoma", Font.BOLD, 12));
		checkboxMrs.setBounds(81, 264, 70, 20);
		contentPane.add(checkboxMrs);

		checkboxMs = new JCheckBox("Ms");
		Title.add(checkboxMs);
		checkboxMs.setFont(new Font("Tahoma", Font.BOLD, 12));
		checkboxMs.setBounds(135, 264, 59, 20);
		contentPane.add(checkboxMs);

		JLabel lblNewLabel_4_1 = new JLabel("Disability");
		lblNewLabel_4_1.setForeground(new Color(128, 0, 128));
		lblNewLabel_4_1.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_4_1.setBounds(328, 427, 95, 14);
		contentPane.add(lblNewLabel_4_1);

		chckbxYes = new JCheckBox("Yes");
		Disability.add(chckbxYes);
		chckbxYes.setFont(new Font("Tahoma", Font.BOLD, 12));
		chckbxYes.setBounds(435, 424, 70, 20);
		contentPane.add(chckbxYes);

		chckbxNo = new JCheckBox("No");
		Disability.add(chckbxNo);
		chckbxNo.setFont(new Font("Tahoma", Font.BOLD, 12));
		chckbxNo.setBounds(489, 424, 52, 20);
		contentPane.add(chckbxNo);

		imagelabel = new JLabel("");
		imagelabel.setBounds(0, 0, 590, 237);
		contentPane.add(imagelabel);
		image = new ImageIcon(this.getClass().getResource("Passenger.jpg"));
		imagelabel.setIcon(image);

		JLabel lblNewLabel_5 = new JLabel("No of Bags");
		lblNewLabel_5.setForeground(new Color(128, 0, 128));
		lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 13));
		lblNewLabel_5.setBackground(new Color(128, 0, 128));
		lblNewLabel_5.setBounds(20, 434, 81, 23);
		contentPane.add(lblNewLabel_5);

		Donebutton.addActionListener(new ActionListener()                               // ERROR HANDELING 
				{
			@Override
			public void actionPerformed(ActionEvent e) {


				

				//add if here
				if (!(Fname.getText().matches("[a-zA-z-]+")) 
						|| (Fname.getText() == null) 
						|| Fname.getText().isEmpty()
						|| Fname.getText().isBlank()) {

					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please Enter Correct First Name" , "Error", JOptionPane.ERROR_MESSAGE); 
					return;
				}
				else
				{
					System.out.println("Thankyou");
				}


				////////////////////////////////////////////////////////////


				if (!(Lname.getText().matches("[a-zA-z-]+")) 
						|| (Lname.getText() == null) 
						|| Lname.getText().isEmpty()
						|| Lname.getText().isBlank()) {

					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please Enter Correct Last Name", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				else
				{
					System.out.println("Thankyou");
				}


				////////////////////////////////////////////////////////////

				Date today = Calendar.getInstance().getTime();

				fromdate =((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
				//				DateofBirth.setText(fromdate);
				if (!(fromdate.matches("(^(((0[1-9]|1[0-9]|2[0-8])[\\/](0[1-9]|1[012]))|((29|30|31)[\\/](0[13578]|1[02]))|((29|30)[\\/](0[4,6,9]|11)))[\\/](19|[2-9][0-9])\\d\\d$)|(^29[\\/]02[\\/](19|[2-9][0-9])(00|04|08|12|16|20|24|28|32|36|40|44|48|52|56|60|64|68|72|76|80|84|88|92|96)$)"))
						|| (fromdate == null) //ask sir regarding this regex // 
						|| fromdate.isEmpty()		
						|| fromdate.isBlank()
						|| dateChooser.getDate().after(today)) {
					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please Enter Correct Date "+ " , Hint : Format is DD/MM/YYYY" , "Error", JOptionPane.ERROR_MESSAGE);	 
					return;

				}
				else
				{
					System.out.println("Thankyou");
				}
				Calculations.getAge();
				if (age > 70) {
					JOptionPane.showMessageDialog(null, "Since your age is " + age + " You are Eligable for a Free Meal");
				}
				else if (age <18 && age > 13)
				{
					JOptionPane.showMessageDialog(null, "Since your age is " + age + " You must be accompanied by an Adult");
				}
				else if (age < 13) {
					JOptionPane.showMessageDialog(null, "Since your age is " + age + " You should hold the same passport number as one of your parents");
				}

				//				Date dob = dateChooser.getDate();
				//				if (dob != null) {
				//					LocalDate dobLocalDate = LocalDate.ofInstant(dob.toInstant(), dateChooser.getCalendar().getTimeZone().toZoneId());
				//					LocalDate currentDate = LocalDate.now();
				//					int age = Period.between(dobLocalDate, currentDate).getYears();
				//					JOptionPane.showMessageDialog(null, "Ur age is " + age);


				//				String[] split = fromdate.split("/");
				//				int day = Integer.parseInt(split[0]);
				//				int month =  Integer.parseInt(split[1]);
				//				int year =  Integer.parseInt(split[2]);
				//				 LocalDate birthday = LocalDate.of(day, month, year);
				//				years =  Period.between(today, birthday).getYears();
				////				return years;
				//				JOptionPane.showMessageDialog(null,"Your age is " + years,"Proceed",JOptionPane.INFORMATION_MESSAGE);
				//				}


				//				String fromdate =((JTextField)dateChooser.getDateEditor().getUiComponent()).getText();
				//				DateofBirth.setText(fromdate);
				//				if (!(DateofBirth.getText().matches("(^(((0[1-9]|1[0-9]|2[0-8])[\\/](0[1-9]|1[012]))|((29|30|31)[\\/](0[13578]|1[02]))|((29|30)[\\/](0[4,6,9]|11)))[\\/](19|[2-9][0-9])\\d\\d$)|(^29[\\/]02[\\/](19|[2-9][0-9])(00|04|08|12|16|20|24|28|32|36|40|44|48|52|56|60|64|68|72|76|80|84|88|92|96)$)"))
				//						|| (DateofBirth == null) //ask sir regarding this regex // 
				//						|| DateofBirth.getText().isEmpty()
				//						|| DateofBirth.getText().isBlank()) {
				//					System.out.println("ERROR");
				//					JOptionPane.showMessageDialog(null, "Please Enter Correct Date"
				//							+ " , Hint : Format is DD/MM/YYYY");                                  /// ASK SIRRRRRRRRRRRRRR!!!!!!!!!!!!!
				//					return;
				//				}
				//				else
				//				{
				//					System.out.println("Thankyou");
				//				}


				////////////////////////////////////////////////////////////


				if (!(Nationality.getText().matches("[a-zA-z-]+")) 
						|| (Nationality.getText() == null) 
						|| Nationality.getText().isEmpty()
						|| Nationality.getText().isBlank()) {

					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please Enter Correct Nationality", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				else
				{
					System.out.println("Thankyou");
				}


				////////////////////////////////////////////////////////////	


				if (!(TeleNumber.getText().matches("^(\\d{3}[- ]?){2}\\d{5}$")) //     /^\+(?:[0-9]??)$/  ///^\+(?:[0-9]??)$/
						|| (TeleNumber.getText() == null) 
						|| TeleNumber.getText().isEmpty()
						|| TeleNumber.getText().isBlank()) {

					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please Enter Correct Telephone Number, =Hint : 11 digits(without country code)", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				else
				{
					System.out.println("Thankyou");
				}
				/////////////////////////////////////////////////////////


				if (!(Pattern.matches("^[a-zA-Z0-9]+[@]{1}+[a-zA-Z0-9]+[.]{1}+[a-zA-Z0-9]+$", Email.getText()))
						|| (Email.getText() == null) 
						|| Email.getText().isEmpty()
						|| Email.getText().isBlank())
				{
					JOptionPane.showMessageDialog(null, "Please enter a valid email", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				else
				{
					System.out.println("thankyou");

				}

				//				if (!(Email.getText().matches("^[a-zA-Z0-9_+&*-]+(?:\\\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\\\.)+[a-zA-Z]{2,7}$"))
				//			|| (Email.getText() == null) 
				//			|| Email.getText().isEmpty()
				//		|| Email.getText().isBlank()) {
				//			/////////////// ask sir
				//								
				//			System.out.println("ERROR");
				//				JOptionPane.showMessageDialog(null, "Please Enter Correct Email");
				//			return;
				//			else
				//				{
				//		System.out.println("Thankyou");



				//	String regex = "/^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$/";
				//			//"^[a-zA-Z0-9](0,30)[@][a-zA-Z0-9](0-10)[.][a-zA-Z](0-5)$";
				//		Pattern pattern = Pattern.compile(regex);
				//		Matcher match=pattern.matcher(Email.getText());
				//		if (!match.matches() 
				//		|| (Email.getText() == null)
				//		|| Email.getText().isEmpty()
				//		|| Email.getText().isBlank())
				//			{
				//			System.out.println("ERROR");
				//			JOptionPane.showMessageDialog(null, "Please Enter Correct Email");
				//			return;
				//			}
				//			else {
				//				System.out.println("Thankyou");
				//			}

				///////////////////////////////////////////////////////////



				if (!(PassNumber.getText().matches("^(?!^0+$)[a-zA-Z0-9]{3,20}$")) //     /^\+(?:[0-9]??)$/
						|| (PassNumber.getText() == null) 
						|| PassNumber.getText().isEmpty()
						|| PassNumber.getText().isBlank()) {

					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please enter a correct Passport Number", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				else
				{
					System.out.println("Thankyou");
				}


				///////////////////////////////////////////////////////////


				if (!(Ccode.getText().matches("^\\+\\d{1,4}\\s*$")) //     /^(\\+?\\d{1,3}|\\d{1,4})$/    //"^(\\+\\d{1,3}( )?)?((\\(\\d{1,3}\\))|\\d{1,3})[- .]?\\d{3,4}[- .]?\\d{4}$"
						|| (Ccode.getText() == null) 
						|| Ccode.getText().isEmpty()
						|| Ccode.getText().isBlank()) {

					System.out.println("ERROR");
					JOptionPane.showMessageDialog(null, "Please enter a correct Country Code, Hint: (+1) ", "Error", JOptionPane.ERROR_MESSAGE);
					return;
				}
				else
				{
					System.out.println("Thankyou");
				}


				///////////////////////////////////////////////////////////



				for(int i=0; i<1; i++){
					System.out.print(Passenger.toString());}

				if (chckbxYes.isSelected())
				{
					int answer = JOptionPane.showConfirmDialog(null,"Do you require wheelchair assistance","Assistance",JOptionPane.YES_NO_OPTION);  // for wheelchair
					if (answer == 0) {
						JOptionPane.showMessageDialog(null,"A front Row seat will be provided to assist you","Information",JOptionPane.INFORMATION_MESSAGE);
						String disability = "Wheelchair Required";
					}
				}


				Calculations.TicketGenerator();
				JOptionPane.showMessageDialog(null,"Your Ticket number has been Generated "+"\n Ticket Number: " + TicketNumber ,"Information",JOptionPane.INFORMATION_MESSAGE);



				if (checkboxMr.isSelected())
				{
					JOptionPane.showMessageDialog(null," Thankyou Mr " + Fname.getText() + ", Have a wonderful Flight ","Proceed",JOptionPane.INFORMATION_MESSAGE);
				}
				else if (checkboxMrs.isSelected())
				{
					JOptionPane.showMessageDialog(null," Thankyou Mrs " + Fname.getText() + ", Have a wonderful Flight ","Proceed",JOptionPane.INFORMATION_MESSAGE);
				}
				else
				{
					JOptionPane.showMessageDialog(null," Thankyou Ms " + Fname.getText() + ", Have a wonderful Flight ","Proceed",JOptionPane.INFORMATION_MESSAGE);
				}

				

//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");
//				Passenger.add ("Zear data....");


				Passenger.add(Fname.getText());
				Passenger.add(Lname.getText());
				Passenger.add(fromdate);
				Passenger.add(Nationality.getText());
				Passenger.add(TeleNumber.getText());
				Passenger.add(Email.getText());
				Passenger.add(PassNumber.getText());
				Passenger.add(Ccode.getText());
				Passenger.add(Integer.toString(TicketNumber));
				Passenger.add(comboBoxbags.getSelectedItem().toString());
				Passenger.add(comboBoxdept.getSelectedItem().toString());
				Passenger.add(comboBoxarr.getSelectedItem().toString());

				//Passenger.add(WeightWindow.weights.get(0).toString());        //this is causing weird errors , sometimes it works and sometimes it stops and doesn't let GUI open a new window.
				//Passenger.add(disability);      								// both of these do not let the second passenger window open. Reason Unknown to me.
				//if i remove both from comments they do not give error. but 2nd GUI window doesnt open.


				Done = true;

			}
				});

		Integer[] integers = {1,2,3,4,5,6,7,8,9,10};
		comboBoxbags = new JComboBox(integers);
		comboBoxbags.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				//				ArrayList<String> bags = new ArrayList<String>();
				//				bags.add(comboBoxbags.getSelectedItem().toString());

				if(e.getSource()==comboBoxbags) {
					if (comboBoxbags.getSelectedItem().equals(1) || comboBoxbags.getSelectedItem().equals(2))
					{
					}
					else
					{
						JOptionPane.showMessageDialog(null,"3 or more bags will be charged extra as per airline policy.","Alert",JOptionPane.INFORMATION_MESSAGE);
					}
				}

				//////////////////////////////////
			}
		});
		comboBoxbags.setBounds(126, 435, 52, 22);
		contentPane.add(comboBoxbags);

		Weightbutton = new JButton("Weight of each Bag");
		Weightbutton.setFocusable(false);
		Weightbutton.setFont(new Font("Tahoma", Font.BOLD, 11));
		Weightbutton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {

				WeightWindow mywindow = new WeightWindow();                  // to open new weight window
				mywindow.setVisible(true);

			}
		});
		Weightbutton.setBackground(new Color(128, 128, 128));
		Weightbutton.setForeground(new Color(128, 0, 128));
		Weightbutton.setBounds(20, 481, 154, 23);
		contentPane.add(Weightbutton);

		dateChooser = new JDateChooser();
		dateChooser.setDateFormatString("dd/MM/yyyy");
		dateChooser.setBounds(20, 385, 180, 20);
		contentPane.add(dateChooser);

		JLabel seatchooserdept = new JLabel("Depature Seat");
		seatchooserdept.setForeground(new Color(128, 0, 128));
		seatchooserdept.setFont(new Font("Tahoma", Font.BOLD, 12));
		seatchooserdept.setBounds(449, 455, 107, 14);
		contentPane.add(seatchooserdept);

		JLabel seatchooserarr = new JLabel("Arrival Seat");
		seatchooserarr.setForeground(new Color(128, 0, 128));
		seatchooserarr.setFont(new Font("Tahoma", Font.BOLD, 12));
		seatchooserarr.setBounds(449, 496, 107, 14);
		contentPane.add(seatchooserarr);

		comboBoxdept = new JComboBox(MainClass.seats);
		comboBoxdept.setBounds(328, 452, 81, 22);
		contentPane.add(comboBoxdept);

		comboBoxarr = new JComboBox(MainClass.seats);
		comboBoxarr.setBounds(328, 493, 81, 22);
		contentPane.add(comboBoxarr);

		JLabel lblNewLabel_6 = new JLabel("");
		lblNewLabel_6.setForeground(Color.BLACK);
		lblNewLabel_6.setBackground(Color.DARK_GRAY);
		ImageIcon img = new ImageIcon(this.getClass().getResource("logo.jpg"));
		lblNewLabel_6.setBounds(328, 629, 235, 100);
		lblNewLabel_6.setIcon(img);
		contentPane.add(lblNewLabel_6);
	}
}
