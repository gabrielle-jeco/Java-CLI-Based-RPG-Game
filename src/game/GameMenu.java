package game;

import java.util.Scanner;

import main.MainMenu;

public class GameMenu {
	
	public GameMenu(){
		menu();
	}
	
	private void menu() {
		Scanner sc = new Scanner(System.in);
		int opt;
		
		do {
			MainMenu.cls();
			
			System.out.println("Welcome to the Game");
			for(int i = 0; i < 25; i++) {
				System.out.print("-");
			}
			System.out.println();
			
			System.out.println("1. Start Game\n2. Game Guide\n3. Exit Game");
			System.out.print(">> ");
			opt = sc.nextInt();
			sc.nextLine();
			
			switch(opt) {
				case 1:{
					new Explore();
					break;
				}
				case 2:{
					gameGuide();
					break;
				}
				case 3:{
					break;
				}
			}
		}while(opt != 3);
	}
	
	private void gameGuide() {
		MainMenu.cls();
		System.out.println("Hello this is the case maker writing, this game is inspired by my favorite game of all time that is DOTA the game is really simple"
				+ "\nwhere you move inside the game using general controls, In the game you can collect coins as you move. You can also meet enemies while going"
				+ "\nthrough the grass in the game. If you have killed an enemy you will be rewarded money that you can use again to buy the item\r\n"
				+ "\r\n"
				+ "\r\n"
				+ "Character Informations\r\n"
				+ "\r\n"
				+ "  Coin : O\r\n"
				+ "  Grass : v | V\r\n"
				+ "  Character : X\r\n"
				+ "  Wall : #\r\n"
				+ "\r\n"
				+ "\r\n"
				+ "Keybind Information\r\n"
				+ "\r\n"
				+ "  w          : Move character up\r\n"
				+ "  a          : Move character left\r\n"
				+ "  s          : Move character down\r\n"
				+ "  d          : Move character right\r\n"
				+ "  i          : Show all character's item\r\n"
				+ "  z          : Shop Menu\r\n"
				+ "  e          : Exit game and save your information");
		
		MainMenu.confirm();
	}
}
