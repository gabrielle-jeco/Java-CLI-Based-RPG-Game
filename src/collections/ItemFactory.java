package collections;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Vector;

import item.Defensive;
import item.Item;
import item.Offensive;
import item.Spell;

public class ItemFactory {

	public static Vector<Vector<Item>> itemList;
	
	public static void readItems() {
		itemList = new Vector<>();
		Vector<Item> offensive = new Vector<>();
		Vector<Item> defensive = new Vector<>();
		Vector<Item> spell = new Vector<>();
		Item items;
		
		File file = new File("./item.txt");
		try {
			Scanner sc = new Scanner(file);
			
			while(sc.hasNextLine()) {
				String line = sc.nextLine();
				String[] itemDetail = line.split("#");
				
				switch(itemDetail[2]) {
					case "offensive":{
						items = new Offensive(itemDetail[0], itemDetail[1], itemDetail[2], Integer.valueOf(itemDetail[3]),
												Integer.valueOf(itemDetail[4]), Integer.valueOf(itemDetail[5]));
						offensive.add(items);
						break;
					}
					case "defensive":{
						items = new Defensive(itemDetail[0], itemDetail[1], itemDetail[2], Integer.valueOf(itemDetail[3]),
												Integer.valueOf(itemDetail[4]), Integer.valueOf(itemDetail[5]));
						defensive.add(items);
						break;
					}
					case "spell":{
						items = new Spell(itemDetail[0], itemDetail[1], itemDetail[2], Integer.valueOf(itemDetail[3]),
												Integer.valueOf(itemDetail[4]), Integer.valueOf(itemDetail[5]));
						spell.add(items);
						break;
					}
				}
			}
			
			itemList.add(offensive);
			itemList.add(defensive);
			itemList.add(spell);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			System.out.println("An error occured");
			System.exit(1);
		}
	}
}
