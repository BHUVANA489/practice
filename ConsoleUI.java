package com.student.controller;

import java.util.Scanner;

import com.student.model.Student;

public class ConsoleUI {
   private static long id = 0;
	private static final StudentController CONTROLLER = new StudentController();
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		
		boolean value = true;
		
		while(value) {
			System.out.println("1.Save 2. retrieve 3. Exit");
			int choice = scanner.nextInt();
			scanner.nextLine();
			switch(choice) {
			
			case 1 : ConsoleUI.save(scanner);
					 break;
			case 2 : ConsoleUI.getAll();
					 break;
			case 3 :  value =false;
				     System.out.println("App is exited.");
					 break;
			default: System.out.println("Invalid choice");
			}
		}
	}
	private static void getAll() {
     CONTROLLER.getAll();
    
		
	}
	private static void save(Scanner scanner) {
		System.out.println("Enter name:");
		String name = scanner.nextLine();
		System.out.println("Enter eng marks:");
		double english = scanner.nextDouble();
		System.out.println("Enter  math marks  :");
		double math = scanner.nextDouble();

		System.out.println("Enter sci marks:");
		double sci = scanner.nextDouble();

        ConsoleUI.id++;
		 CONTROLLER.save(new Student(id,name,english,math,sci));
	}

}