package game;

import java.util.Random;
import java.util.Scanner;
import java.util.Vector;

import collections.PlayerFactory;
import entity.Player;
import item.Item;
import main.MainMenu;

public class Explore {

	private final int MAP_HEIGHT = 300;
	private final int MAP_WIDTH = 300;
	private final int VIEWPORT_HEIGHT = 15;
	private final int VIEWPORT_WIDTH = 35;
	private final char map[][] = new char[MAP_HEIGHT][MAP_WIDTH];
	private final char PLAYER = 'X';
	private final char GRASS1 = 'v';
	private final char GRASS2 = 'V';
	private final char WALLS = '#';
	private final char COINS = 'O';
	private char nextChar;
	private char prevChar;
	private int x;
	private int y;
	private int playerX;
	private int playerY;
	private int xOld;
	private int yOld;
	private Random rand;
	
	public Explore() {
		initialize();
		generateTerrain();
		inputAndMove();
	}
	
	private void initialize() {
		this.x = MAP_WIDTH;
		this.y = MAP_HEIGHT;
		this.playerX = MAP_WIDTH/2;
		this.playerY = MAP_HEIGHT/2;
		this.xOld = this.playerX;
		this.yOld = this.playerY;
		this.prevChar = ' ';
	}
	
	private void generateTerrain() {
		this.rand = new Random();
		
		for(int i = 0; i < MAP_HEIGHT; i+=3) {
			for(int j = 0; j < MAP_WIDTH; j+=3) {
				char terrainType = rand.nextBoolean() ? ' ' : (rand.nextBoolean() ? (rand.nextBoolean() ? GRASS1 : GRASS2) : WALLS);
				
				for(int k = i; k < Math.min(i + 3, MAP_HEIGHT); k++) {
					for(int l = j; l < Math.min(j + 3, MAP_WIDTH); l++) {
						this.map[k][l] = terrainType;
					}
				}
			}
		}
		
		for(int i = 1; i < MAP_HEIGHT-1; i++) {
			for(int j = 1; j < MAP_WIDTH-1; j++) {
				if(this.map[i][j] != ' ') {
					if((this.map[i-1][j] != this.map[i][j] && this.map[i-1][j] != ' ') ||
					   (this.map[i+1][j] != this.map[i][j] && this.map[i-1][j] != ' ') ||
					   (this.map[i][j-1] != this.map[i][j] && this.map[i][j-1] != ' ') ||
					   (this.map[i][j+1] != this.map[i][j] && this.map[i][j+1] != ' ')) {
						this.map[i][j] = ' ';
					}
				}
			}
		}
		
		int coins = 0;
		while(coins < 200) {
			int i = rand.nextInt(MAP_HEIGHT);
			int j = rand.nextInt(MAP_WIDTH);
			
			if(this.map[i][j] == ' ') {
				this.map[i][j] = COINS;
				coins++;
			}
		}
	}
	
	private void displayAndCheck() {
		if(this.map[this.playerY][this.playerX] == 'v' || this.map[this.playerY][this.playerX] == 'V') {
			if(rand.nextInt(100) < 30) {
				new Battle();
			}
		}
		
		int startX = Math.max(0, (this.x/2)-(VIEWPORT_WIDTH/2));
		int startY = Math.max(0, (this.y/2)-(VIEWPORT_HEIGHT/2));
		int endX = Math.min(300, startX+VIEWPORT_WIDTH);
		int endY = Math.min(300, startY+VIEWPORT_HEIGHT);

		if(this.nextChar == ' ') {
			this.map[this.playerY][this.playerX] = this.PLAYER;
			this.map[this.yOld][this.xOld] = this.prevChar;
		}else if(this.nextChar == 'v' || this.nextChar == 'V'){
			this.map[this.playerY][this.playerX] = this.nextChar;
			this.map[this.yOld][this.xOld] = this.prevChar;
		}else if(this.map[this.playerY][this.playerX] == 'O') {
			int money = PlayerFactory.player.getMoney();
			money += 50;
			PlayerFactory.player.setMoney(money);
			
			this.map[this.yOld][this.xOld] = ' ';
		}
		this.prevChar = this.nextChar;
		
		for(int y = startY; y < endY; y++) {
			for(int x = startX; x < endX; x++) {
				System.out.print(this.map[y][x]);
			}
			System.out.println();
		}
		System.out.println();
	}
	
	private void inputAndMove() {
		Scanner sc = new Scanner(System.in);
		String direction = "";
		
		MainMenu.cls();
		
		displayAndCheck();
		
		do {
			System.out.println(PlayerFactory.player.toString());
			
			System.out.print(">> ");
			
			try {	
				direction = sc.nextLine();
				Character.toLowerCase(direction.charAt(0));
			}catch (StringIndexOutOfBoundsException e) {
				
			}
			
			MainMenu.cls();
			
			switch(direction) {
				case "w":{
					if(this.map[this.playerY-1][this.playerX] != '#') {
						this.playerY -= 1;
						this.nextChar = this.map[this.playerY][this.playerX];
						this.y -= 2;
						displayAndCheck();
						this.yOld = this.playerY;
					}else {
						displayAndCheck();
					}
					break;
				}
				case "s":{
					if(this.map[this.playerY+1][this.playerX] != '#') {
						this.playerY += 1;
						this.nextChar = this.map[this.playerY][this.playerX];
						this.y += 2;
						displayAndCheck();
						this.yOld = this.playerY;
					}else {
						displayAndCheck();
					}
					break;
				}
				case "a":{
					if(this.map[this.playerY][this.playerX-1] != '#') {
						this.playerX -= 1;
						this.nextChar = this.map[this.playerY][this.playerX];
						this.x -= 2;
						displayAndCheck();
						this.xOld = this.playerX;
					}else {
						displayAndCheck();
					}
					break;
				}
				case "d":{
					if(this.map[this.playerY][this.playerX+1] != '#') {
						this.playerX += 1;
						this.nextChar = this.map[this.playerY][this.playerX];
						this.x += 2;
						displayAndCheck();
						this.xOld = this.playerX;
					}else {
						displayAndCheck();
					}
					break;
				}
				case "i":{
					displayPlayerItem();
					displayAndCheck();
					break;
				}
				case "z":{
					new Shop();
					displayAndCheck();
					break;
				}
				case "e":{
					break;
				}
				default:{
					displayAndCheck();
					break;
				}
			}
		}while(!direction.equalsIgnoreCase("e"));
		saveAndExit();
	}
	
	private void displayPlayerItem() {
		MainMenu.cls();
		
		if(PlayerFactory.player.getOffensiveItem().isEmpty()
			&& PlayerFactory.player.getDefensiveItem().isEmpty()
			&& PlayerFactory.player.getSpellItem().isEmpty()) {
			System.out.println("No item available currently");
			MainMenu.confirm();
		}
		
		System.out.println("Inventory\n");
		System.out.println("ID \t Name \t\t\tType \t\tPrice \t Damage/Deflect Usage Left/Mana Usage");
		for(int i = 0; i < 95; i++) {
			System.out.print("-");
		}
		System.out.println();
		for(Vector<Item> i : PlayerFactory.player.getAllItem()) {
			for(Item j : i) {
				System.out.println(j.toString());
			}
		}
		for(int i = 0; i < 95; i++) {
			System.out.print("-");
		}
		System.out.println();
		MainMenu.confirm();
		MainMenu.cls();
	}
	
	private void saveAndExit() {
		Player p = new Player(); 
		p = PlayerFactory.player;
		PlayerFactory.playerList.add(p);
		PlayerFactory.writePlayer();
	}
}
