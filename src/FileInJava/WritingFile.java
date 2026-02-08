package FileInJava;

import java.io.FileWriter;
import java.io.IOException;

public class WritingFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			FileWriter myfileWriter = new FileWriter("C:\\FilesInJava\\MrKhan.txt");
			
			myfileWriter.write("I'm gonna sip on this drink when I'm...up!!");
			myfileWriter.write("It's not good enough for me since I've been with you!!");
			myfileWriter.close();
			
			System.out.println("Successfully wrote to the file");
			
		} catch (IOException e) {
			System.out.println("Something went wrong");;
			e.printStackTrace();
		}

	}

}
