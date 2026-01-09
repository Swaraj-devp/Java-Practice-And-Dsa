package com.session;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Filewriter {

	public static void main(String[] args) throws IOException{
		FileWriter fw =new FileWriter("C:\\Users\\swara\\OneDrive\\Documents\\Desktop\\file uploading\\filewriter.txt");
		BufferedWriter bw= new BufferedWriter(fw);
		bw.write("swaraj");
		bw.newLine();
		bw.write("priyanka");
		bw.newLine();
		bw.write("mayuri");
		bw.newLine();
		bw.write("prashant");
		bw.newLine();
		bw.write("shidhu");
		bw.newLine();
		bw.close();
   
		
	}

}
