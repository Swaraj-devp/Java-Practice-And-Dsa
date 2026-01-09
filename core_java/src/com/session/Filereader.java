package com.session;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Filereader {

	public static void main(String[] args){
		try {
			FileReader fr = new FileReader ("C:\\Users\\swara\\OneDrive\\Documents\\Desktop\\file uploading\\filewriter.txt");
			BufferedReader br = new BufferedReader (fr);
			
			String line = null;
			while ((line = br.readLine ())!=null) {
			System.out.println(line);
			}
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		System.out.println("Finish");
	  }
}

