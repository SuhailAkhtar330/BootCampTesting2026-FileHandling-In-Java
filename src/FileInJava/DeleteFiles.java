package FileInJava;

import java.io.File;

public class DeleteFiles {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		File myfile = new File("C:\\FilesInJava\\education.txt");
		
		if(myfile.delete()) {
			
			System.out.println("Deleted the file: "+ myfile.getName());
			
		} else {
			
			System.out.println("Something went wrong -- file doesn't exists");
			
		}
	}

}
