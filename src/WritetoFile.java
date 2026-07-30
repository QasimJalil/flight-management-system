import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;

public class WritetoFile {

	public static  void Writingtofile() throws IOException {
		
		//File Filename = new File("C:\\Users\\qasim\\Desktop\\Output.txt");
		File Filename = new File("/Users/qasimjalil/Desktop/Output.txt");
		
		FileWriter fw = new FileWriter(Filename); 
		Writer output = new BufferedWriter(fw);
		
		int size = MainClass.Passengers.size();
		

		for(int i = 0 ; i < size ; i++)
		{
			output.write(MainClass.Passengers.get(i).toString() + "\n");         
		}
		output.close(); 

		
		
//		FileWriter output = new FileWriter("C:\\Users\\qasim\\Desktop\\Output.txt");
//		BufferedWriter br = new BufferedWriter(output);
//            
//			for (String str : PassengerGUI.Passenger)                 // this works too but cant seem to add space or create difference between each passenger details.
//			{
//				br.write(str + ",");
//				
//			}
//			br.close();
//	
	}
}
