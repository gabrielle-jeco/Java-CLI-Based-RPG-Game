package game;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Vector;

import collections.ItemFactory;
import collections.PlayerFactory;
import item.Defensive;
import item.Item;
import item.Offensive;
import item.Spell;
import main.MainMenu;

public class Shop {

	private Vector<Item> offensive = new Vector<>();
	private Vector<Item> defensive = new Vector<>();
	private Vector<Item> spell = new Vector<>();
	private Vector<Item> playerOffensive = new Vector<>();
	private Vector<Item> playerDefensive = new Vector<>();
	private Vector<Item> playerSpell = new Vector<>();
	private Item wishList;
	private Item playerItem;
	private Item boughtItem;
	private int moneyLeft;
	
	public Shop() {
		shop();
	}
	
	private void shop() {
		Scanner sc = new Scanner(System.in);
		int opt = -1;
		
		do {
			MainMenu.cls();
			
			System.out.println("Item Shop");
			for(int i = 0; i < 25; i++) {
				System.out.print("-");
			}
			System.out.println();
			
			System.out.println("1. Offensive Item\n2. Defensive Item\n3. Spell Item\n4. Exit Shop");
			System.out.print(">> ");
			
			try {
				opt = sc.nextInt();
				sc.nextLine();
			}catch (InputMismatchException e) {
				System.out.println("Please enter a valid integer");
			}
			
			switch(opt) {
				case 1:{
					buyOffensiveItem();
					break;
				}
				case 2:{
					buyDefensiveItem();
					break;
				}
				case 3:{
					buySpellItem();
					break;
				}
				case 4:{
					break;
				}
			}
		}while(opt != 4);
		MainMenu.cls();
	}
	
	private void showOffensiveItem() {
		System.out.println("ID \t Name \t\t\tType \t\tPrice \t Damage \tMax Usage");
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
		for(Item i : offensive) {
			System.out.println(i.toString());
		}
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
	}
	
	private Item getOffensiveItem(String id) {
		for(Item i : offensive) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private Item getPlayerOffensiveItem(String id) {
		for(Item i : playerOffensive) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private void buyOffensiveItem() {
		offensive = ItemFactory.itemList.get(0);
		playerOffensive = PlayerFactory.player.getOffensiveItem();
		
		Scanner sc = new Scanner(System.in);
		String id;
		
		MainMenu.cls();
		System.out.println("Offensive Item Shop\n");
		showOffensiveItem();
		
		System.out.print("Enter item ID: ");
		id = sc.nextLine();
		
		wishList = getOffensiveItem(id);
		
		if(wishList == null) {
			System.out.println("ID does not exist");
			MainMenu.confirm();
			return;
		}
		
		if(PlayerFactory.player.getMoney() < wishList.getPrice()) {
			System.out.println("Not enough money");
			MainMenu.confirm();
			return;
		}
		
		boughtItem = new Offensive();
		boughtItem.copy(wishList);
		
		if(playerOffensive.isEmpty()) {
			playerOffensive.add(boughtItem);
			
			moneyLeft = PlayerFactory.player.getMoney();
			moneyLeft -= wishList.getPrice();
			PlayerFactory.player.setMoney(moneyLeft);
			
			System.out.println("Item bought!");
			MainMenu.confirm();
			return;
		}
		
		playerItem = getPlayerOffensiveItem(id);
		
		if(playerItem == null) {
			playerOffensive.add(boughtItem);
			
			moneyLeft = PlayerFactory.player.getMoney();
			moneyLeft -= wishList.getPrice();
			PlayerFactory.player.setMoney(moneyLeft);
			
			System.out.println("Item bought!");
			MainMenu.confirm();
			return;
		}
		
		playerItem.setUsage(wishList.getUsage());
		
		moneyLeft = PlayerFactory.player.getMoney();
		moneyLeft -= wishList.getPrice();
		PlayerFactory.player.setMoney(moneyLeft);
		
		System.out.println("You already have this item");
		System.out.println("Max usage replenished");
		MainMenu.confirm();
	}
	
	private void showDefensiveItem() {
		System.out.println("ID \t Name \t\t\tType \t\tPrice \t Deflect \tMax Usage");
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
		for(Item i : defensive) {
			System.out.println(i.toString());
		}
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
	}
	
	private Item getDefensiveItem(String id) {
		for(Item i : defensive) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private Item getPlayerDefensiveItem(String id) {
		for(Item i : playerDefensive) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private void buyDefensiveItem() {
		defensive = ItemFactory.itemList.get(1);
		playerDefensive = PlayerFactory.player.getDefensiveItem();
		
		Scanner sc = new Scanner(System.in);
		String id;
		
		MainMenu.cls();
		System.out.println("Defensive Item Shop\n");
		showDefensiveItem();
		
		System.out.print("Enter item ID: ");
		id = sc.nextLine();
		
		wishList = getDefensiveItem(id);
		
		if(wishList == null) {
			System.out.println("ID does not exist");
			MainMenu.confirm();
			return;
		}
		
		if(PlayerFactory.player.getMoney() < wishList.getPrice()) {
			System.out.println("Not enough money");
			MainMenu.confirm();
			return;
		}
		
		boughtItem = new Defensive();
		boughtItem.copy(wishList);
		
		if(playerDefensive.isEmpty()) {
			playerDefensive.add(boughtItem);
			
			moneyLeft = PlayerFactory.player.getMoney();
			moneyLeft -= wishList.getPrice();
			PlayerFactory.player.setMoney(moneyLeft);
			
			System.out.println("Item bought!");
			MainMenu.confirm();
			return;
		}
		
		playerItem = getPlayerDefensiveItem(id);
		
		if(playerItem == null) {
			playerDefensive.add(boughtItem);
			
			moneyLeft = PlayerFactory.player.getMoney();
			moneyLeft -= wishList.getPrice();
			PlayerFactory.player.setMoney(moneyLeft);
			
			System.out.println("Item bought!");
			MainMenu.confirm();
			return;
		}
		
		playerItem.setUsage(wishList.getUsage());
		
		moneyLeft = PlayerFactory.player.getMoney();
		moneyLeft -= wishList.getPrice();
		PlayerFactory.player.setMoney(moneyLeft);
		
		System.out.println("You already have this item");
		System.out.println("Max usage replenished");
		MainMenu.confirm();
	}
	
	private void showSpellItem() {
		System.out.println("ID \t Name \t\t\tType \t\tPrice \t Damage \tMana Usage");
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
		for(Item i : spell) {
			System.out.println(i.toString());
		}
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
	}
	
	private Item getSpellItem(String id) {
		for(Item i : spell) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private Item getPlayerSpellItem(String id) {
		for(Item i : playerSpell) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private void buySpellItem() {
		spell = ItemFactory.itemList.get(2);
		playerSpell = PlayerFactory.player.getSpellItem();
		
		Scanner sc = new Scanner(System.in);
		String id;
		
		MainMenu.cls();
		System.out.println("Spell Item Shop\n");
		showSpellItem();
		
		System.out.print("Enter item ID: ");
		id = sc.nextLine();
		
		wishList = getSpellItem(id);
		
		if(wishList == null) {
			System.out.println("ID does not exist");
			MainMenu.confirm();
			return;
		}
		
		if(PlayerFactory.player.getMoney() < wishList.getPrice()) {
			System.out.println("Not enough money");
			MainMenu.confirm();
			return;
		}
		
		boughtItem = new Spell();
		boughtItem.copy(wishList);
		
		if(playerSpell.isEmpty()) {
			playerSpell.add(boughtItem);
			
			moneyLeft = PlayerFactory.player.getMoney();
			moneyLeft -= wishList.getPrice();
			PlayerFactory.player.setMoney(moneyLeft);
			
			System.out.println("Item bought!");
			MainMenu.confirm();
			return;
		}
		
		playerItem = getPlayerSpellItem(id);
		
		if(playerItem == null) {
			playerSpell.add(boughtItem);
			
			moneyLeft = PlayerFactory.player.getMoney();
			moneyLeft -= wishList.getPrice();
			PlayerFactory.player.setMoney(moneyLeft);
			
			System.out.println("Item bought!");
			MainMenu.confirm();
			return;
		}
		
		System.out.println("You already bought that item");
		System.out.println("You cannot buy another one!");
		MainMenu.confirm();
	}
}
