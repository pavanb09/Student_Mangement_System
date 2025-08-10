package com.studentmangamentsystem;

import java.io.*;
import java.util.Scanner;

public class StudentModel implements RepoInterface{

	
	static final String FILE_NAME = "Student.txt";
	Scanner sc = new Scanner(System.in);
	
	@Override
	public void viewStudents() {
		
		File file = new File(FILE_NAME);
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			System.out.println("Id\tName\tAge\tGrade");
			System.out.println("-------------------------------");
			
			String line;
			while((line = br.readLine()) != null) {
				String[] s = line.split(",");
				System.out.println(s[0] + "\t" + s[1] + "\t" +s[2] + "\t" +s[3]);
			}
			System.out.println();
			
			br.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

	@Override
	public void addStudent() {
		File file = new File(FILE_NAME);
		
		
		try {
			BufferedWriter br = new BufferedWriter(new FileWriter(file,true));
			System.out.println("Enter student Id : ");
			String id = sc.nextLine();
			System.out.println("Enter student Name : ");
			String name = sc.nextLine();
			System.out.println("Enter student Age : ");
			String age = sc.nextLine();
			System.out.println("Enter student Grade : ");
			String grade = sc.nextLine();
			
			br.write(id +"," + name + "," + age + "," + grade);
			br.newLine();
			
			System.out.println("You successfully added student !\n");
			
			br.close();
			
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}

	@Override
	public void searchStudent() {
		File file = new File(FILE_NAME);
		
		try {
			BufferedReader br = new BufferedReader(new FileReader(file));
			String line;
			System.out.println("Enter Student id :  ");
			String id = sc.nextLine();
			System.out.println("Id\tName\tAge\tGrade");
			System.out.println("-------------------------------");
			while((line = br.readLine()) != null) {
				String [] s = line.split(",");
				if( s[0].equals(id)) {
					System.out.println(s[0] + "\t" + s[1] + "\t" +s[2] + "\t" + s[3]);
					break;
				}
			}
			System.out.println();
			
			br.close();
			
		}catch(IOException e) {}
		
			
	}

	@Override
	public void deleteStudent() {
		File file = new File(FILE_NAME);
		File dFile = new File("Dummy.txt");
		try {
			dFile.createNewFile();
			BufferedReader br = new BufferedReader(new FileReader(file));
			BufferedWriter bw = new BufferedWriter(new FileWriter(dFile,true));
			String line;
			System.out.println("Enter id for delete : ");
			String id = sc.nextLine();
			boolean check = false;
			while((line = br.readLine()) != null) {
				
				String[] s = line.split(",");
				if(!s[0].equals(id)) {
					bw.write(s[0] + "," + s[1] + "," + s[2] + "," + s[3]);
					bw.newLine();
				}else {
					check = true;
				}
			}
			
			br.close();
			bw.close();
			file.delete();
			dFile.renameTo(file);
			System.err.println(check?"Deletion Success\n" : "id not Found\n");
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
	}

}
