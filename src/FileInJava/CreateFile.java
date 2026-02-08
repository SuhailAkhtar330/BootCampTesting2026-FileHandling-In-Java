package FileInJava;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			File myfile = new File("C:\\FilesInJava\\MrKhan.txt");
			
			if(myfile.createNewFile()) {
			    System.out.println("File Created: "+ myfile.getName());
			    System.out.println("Absolute path: "+myfile.getAbsolutePath());
			} else {
				System.out.println("File already exists");
			}
			
			//myfile.close();
			
		} catch (IOException e) {
			System.out.println("An error occured"+ e);
			//e.printStackTrace();
		}

	}

}
