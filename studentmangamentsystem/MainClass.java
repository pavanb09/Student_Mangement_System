package com.studentmangamentsystem;

import java.util.Scanner;

public class MainClass {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		StudentModel s = new StudentModel();
		
		
		System.out.println("Welcome to Student Managament System : ");
		int choice;
		
		do {
			System.out.println("1. View Students data");
			System.out.println("2. Add Student");
			System.out.println("3. Search Student by id");
			System.out.println("4. Delete Student by id");
			System.out.println("5. Exits\n");
			
			System.out.println("Choose your option : ");
			choice = Integer.parseInt(sc.nextLine());
			System.out.println();
			
			switch(choice) {
			case 1: 
				s.viewStudents();;
				break;
			case 2: s.addStudent();
				break;
			case 3: s.searchStudent();
				break;
			case 4: s.deleteStudent();
				break;
			case 5: 
				System.out.println("--- Thank you ---");
				System.exit(0);
				break;
			default:
				System.err.println("Enter valid option\n ");
				break;
			}
			
		}while(choice != 5);
		
		sc.close();
		
	}

}
