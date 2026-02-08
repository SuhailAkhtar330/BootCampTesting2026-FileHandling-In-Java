package FileInJava;

import java.io.File;

public class GetFileInformation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		File myfile = new File("C:\\FilesInJava\\MrKhan.txt");
		
		if(myfile.exists()) {
			
			System.out.println("File name: "+ myfile.getName());
			System.out.println("Absolute path: "+ myfile.getAbsolutePath());
			System.out.println("Witeable: "+ myfile.canWrite());
			System.out.println("Readable: "+ myfile.canRead());
			System.out.println("File size in bytes: "+ myfile.length());
			
		} else {
			
			System.out.println("Something went wrong -- file doesn't exist.");
			
		}

	}

}
