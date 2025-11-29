package main;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.Vector;

import collections.BossFactory;
import collections.ItemFactory;
import collections.PlayerFactory;
import item.*;
import entity.*;
import game.GameMenu;

public class MainMenu {
	
	public static void cls() {
		for(int i = 0; i < 100; i++) {
			System.out.println("");
		}
	}
	
	public static void confirm() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Press [ENTER] to continue...");
		sc.nextLine();
	}
	
	public MainMenu() {
		initializeEverything();
		cls();
		System.out.println("Welcome to DOTW");
		confirm();
		menu();
	}
	
	private static void menu() {
		Scanner sc = new Scanner(System.in);
		int opt = 0;
		
		do {
			cls();
			
			System.out.println("Main Menu");
			for(int i = 0; i < 25; i++) {
				System.out.print("-");
			}
			System.out.println();
			
			System.out.println("1. Login\n2. Register\n3. Exit");
			System.out.print(">> ");
			
			try {
				opt = sc.nextInt();
				sc.nextLine();
				
				switch(opt) {
					case 1:{
						login();
						break;
					}
					case 2:{
						register();
						break;
					}
					case 3:{
						break;
					}
					default:{
						System.out.println("\nWRONG\n");
						break;
					}
				}
			}catch (InputMismatchException e) {
				opt = 0;
				System.out.println("\nPlease enter a valid integer");
			}
		}while(opt != 3);
		exit();
	}
	
	public static boolean isRegistered(String email, String password) {
		for(Player p : PlayerFactory.playerList) {
			if(email.equals(p.getName()) && password.equals(p.getPassword())) {
				PlayerFactory.player = p;
				PlayerFactory.playerList.remove(p);
				return true;
			}
		}
		return false;
	}
	
	private static void login() {
		Scanner sc = new Scanner(System.in);
		String email, password;
		
		do {
			cls();
			
			System.out.println("Login");
			for(int i = 0; i < 25; i++) {
				System.out.print("-");
			}
			System.out.println("\nType 'Exit' to quit\n");
			
			System.out.print("Email: ");
			email = sc.nextLine();
			
			if(email.equalsIgnoreCase("exit")) {
				return;
			}
			
			System.out.print("Password: ");
			password = sc.nextLine();
			
			if(password.equalsIgnoreCase("exit")) {
				return;
			}
			
			if(isRegistered(email, password)) {
				System.out.println("\nLogging in...");
				confirm();
				new GameMenu();
				break;
			}else {
				System.out.println("\nInvalid credentials");
				confirm();
			}
		}while(true);
	}
	
	static void initializeEverything() {
		ItemFactory.readItems();
		BossFactory.readBoss();
		PlayerFactory.readPlayers();
	}
	
	private static boolean isValidEmail(String email) {
		int atIndex = email.indexOf("@");
		int dotIndex = email.lastIndexOf(".");
		
		for(Player p : PlayerFactory.playerList) {
			if(email.equals(p.getName())) {
				System.out.println("Email must be unique\n");
				return false;
			}
		}
		if((atIndex <= 0 || atIndex == (email.length()) - 1)) {
			System.out.println("Invalid position of '@' or the email doesn't contain '@'\n");
			return false;
		}
 		if((dotIndex <= 0 || dotIndex == (email.length()) - 1) || dotIndex <= atIndex) {
			System.out.println("Invalid position of '.' or the email doesn't contain '.'\n");
			if(dotIndex <= atIndex) {
				System.out.println("'.' is expected to be after '@'\n");
			}
			return false;
		}
		
		return true;
	}
	
	private static boolean isValidPassword(String password) {
		if(password.length() < 8 || password.length() > 30) {
			System.out.println("Length must be between 8 and 30 inclusive");
			return false;
		}
		return true;
	}
	
	private static void register() {
		Scanner sc = new Scanner(System.in);
		String email, password;
		
		cls();
		
		System.out.println("Register user");
		for(int i = 0; i < 25; i++) {
			System.out.print("-");
		}
		System.out.println("\nType 'Exit' to quit\n");
		
		do {
			System.out.print("Email: ");
			email = sc.nextLine();
			
			if(email.equalsIgnoreCase("exit")) {
				return;
			}
		}while(!isValidEmail(email));
		
		do {
			System.out.print("\nPassword: ");
			password = sc.nextLine();
			
			if(password.equalsIgnoreCase("exit")) {
				return;
			}
		}while(!isValidPassword(password));
		
		Player player = new Player(email, password, 100, 300, 30);
		
		PlayerFactory.playerList.add(player);
		PlayerFactory.writePlayer();
		
		System.out.println("\nRegistered successfully!");
		confirm();
	}
	
	private static void exit() {
		cls();
		
		File file = new File("./logo.txt");
		try {
			Scanner sc = new Scanner(file);
			
			while(sc.hasNextLine()) {
				String line = sc.nextLine();
				System.out.println(line);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("Thank you for using this program");
		}	
	}
}
