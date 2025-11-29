package collections;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
import java.util.Vector;

import entity.Player;

public class PlayerFactory {
	
	public static Vector<Player> playerList;
	public static Player player;

	public static void readPlayers() {
		playerList = new Vector<>();
		Player player = null;
		
		File file = new File("./credential.txt");
		try {
			Scanner sc = new Scanner(file);
			
			while(sc.hasNextLine()) {
				String line = sc.nextLine();
				String[] playerInfo = line.split("#");
				
				switch(playerInfo.length) {
					case 5:{
						player = new Player(playerInfo[0], playerInfo[1], Integer.valueOf(playerInfo[2]), Integer.valueOf(playerInfo[3]), Integer.valueOf(playerInfo[4]));
						break;
					}
					case 6:{
						player = new Player(playerInfo[0], playerInfo[1], Integer.valueOf(playerInfo[2]), Integer.valueOf(playerInfo[3]), Integer.valueOf(playerInfo[4]), playerInfo[5]);
						break;
					}
				}
				
				playerList.add(player);
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("An error occured");
			System.exit(1);
		}
	}
	
	public static void writePlayer() {
		FileWriter writer = null;
		
		try {
			writer = new FileWriter("./credential.txt");
			
			for(Player p : playerList) {
				writer.write(p.writePlayer()+'\n');
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			System.out.println("An error occured");
			System.exit(1);
		}finally {
			try {
				writer.close();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				System.out.println("An error occured");
				System.exit(1);
			}
		}
	}
}
