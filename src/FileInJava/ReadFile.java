package FileInJava;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class ReadFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			File readFile = new File("C:\\FilesInJava\\MrKhan.txt");
			
			Scanner myFileReader = new Scanner(readFile);
			
			while(myFileReader.hasNextLine()) {
				String data = myFileReader.nextLine();
				System.out.println(data);
			}
			
			myFileReader.close();
			
		} catch (FileNotFoundException e) {
			System.out.println("Something went wrong - File not found");
			e.printStackTrace();
		}

	}

}
