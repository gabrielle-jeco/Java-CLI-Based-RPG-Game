package collections;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;
import java.util.Scanner;
import java.util.Vector;

import entity.AgilityMonster;
import entity.Entity;
import entity.IntelligenceMonster;
import entity.StrengthMonster;

public class BossFactory {

	public static Vector<Vector<Entity>> bossList;
	public static Entity boss;
	public static Random rand = new Random();
	
	public static void generateBoss() {
		Vector<Entity> strBoss = BossFactory.bossList.get(0);
		Vector<Entity> intelBoss = BossFactory.bossList.get(1);
		Vector<Entity> agilBoss = BossFactory.bossList.get(2);
		Entity temp;
		
		switch(rand.nextInt(3)) {
			case 0:{
				temp = strBoss.get(rand.nextInt(strBoss.size() - 1));
				boss = new StrengthMonster();
				boss.copy(temp);
				break;
			}
			case 1:{
				temp = intelBoss.get(rand.nextInt(intelBoss.size() - 1));
				boss = new IntelligenceMonster();
				boss.copy(temp);
				break;
			}
			case 2:{
				temp = agilBoss.get(rand.nextInt(agilBoss.size() - 1));
				boss = new AgilityMonster();
				boss.copy(temp);
				break;
			}
		}
	}
	
	public static void readBoss() {
		Random rand = new Random();
		Vector<Entity> strMons = new Vector<>();
		Vector<Entity> intelMons = new Vector<>();
		Vector<Entity> agilMons = new Vector<>();
		Entity monsters;
		bossList = new Vector<>();
		File file = new File("./hero.txt");
		String line;
		int health, dmg;
		
		try {
			Scanner sc = new Scanner(file);
			
			line = sc.nextLine();
			String[] strMonster = line.split("#");
			for(String m : strMonster) {
				dmg = rand.nextInt(11) + 20;
				health = ((rand.nextInt(11) + 200)) - dmg;
				monsters = new StrengthMonster(m, health, dmg);
				
				strMons.add(monsters);
			}
			
			line = sc.nextLine();
			String[] intMonster = line.split("#");
			for(String m : intMonster) {
				dmg = rand.nextInt(11) + 10;
				health = (rand.nextInt(11) + 100);
				monsters = new IntelligenceMonster(m, health, dmg);
				
				intelMons.add(monsters);
			}
			
			line = sc.nextLine();
			String[] agilMonster = line.split("#");
			for(String m : agilMonster) {
				dmg = rand.nextInt(11) + 40;
				health = ((rand.nextInt(11) + 100)) - dmg;
				monsters = new AgilityMonster(m, health, dmg);
				
				agilMons.add(monsters);
			}
			
			bossList.add(strMons);
			bossList.add(intelMons);
			bossList.add(agilMons);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("An error occured");
			System.exit(1);
		}
	}
}
