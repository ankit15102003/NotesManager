package com.NotesManager;

import java.beans.beancontext.BeanContext;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.channels.NonWritableChannelException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import javax.sound.midi.VoiceStatus;


 
public class App 
{
    private static String String;
	public static void main( String[] args ) throws IOException{
        Scanner scanner=new Scanner(System.in);
        int i=0;
        while(true) {
        	
        
            System.out.println("enter 1 the add the note in the file");
            System.out.println("enter the 2 the red the file,so enter the file name");
            System.out.println("if the choice not match the you exit ");
            System.out.println("enter the choice like 1 and 2");
            int choice=scanner.nextInt();
            switch (choice) {
             case 1:
             	addNote(scanner);
             	break;
                    
             case 2:
             	viewNotes();
             	break;

            
            
             default:
             
            	 System.out.println("enter the valid choice");
                 break;
            }

             
         }
            
            
        }
    public static void addNote(Scanner sc) throws IOException {
        String fileName = "output.txet";
      
       	try (FileWriter writer = new FileWriter(fileName, true)) { 
          	
          	// true for append mode
          	writer.write("hellow how are you");
          	System.out.println("Data appended to the file successfully.");
		} 
      	catch (IOException e) {
    		System.out.println("An error occurred while appending"
                               + " to the file: " + e.getMessage());
		}

        
        
     }
    public static void viewNotes() {
        File file=new File("output.txet");
     
        try (FileReader reader = new FileReader(file)) {
           char ch[]=new char[20];
           reader.read(ch);
           for (char c : ch) {
			System.out.print(c);
		
		}
           System.out.println();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }    }
   
    	
    
}

