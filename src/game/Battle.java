package game;

import java.util.InputMismatchException;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
import java.util.Vector;

import collections.BossFactory;
import collections.PlayerFactory;
import entity.AgilityMonster;
import entity.Entity;
import entity.IntelligenceMonster;
import entity.StrengthMonster;
import item.Defensive;
import item.Item;
import main.MainMenu;

public class Battle {
	
	private Vector<Item> def;
	private Vector<Vector<Item>> offenseAndSpell;
	private Random rand = new Random();
	
	public Battle(){
		BossFactory.generateBoss();
		
		System.out.println("You are fighting against...");
		System.out.println(BossFactory.boss.getName());
		System.out.println();
		
		battle();
	}
	
	private void win() {
		System.out.println("You win!");
	}
	
	private void lose() {
		System.out.println("You lose");
	}
	
	private void tied() {
		System.out.println("Tied");
	}
	
	private void battle() {
		boolean playerWin = false, bossWin = false;
		
		if(rand.nextBoolean()) {
			do {
				PlayerFactory.player.reset();
				playerTurn();

				System.out.println("Monster turn");
				selectDefensiveItem();
				bossTurn();
				
				if(PlayerFactory.player.getHealth() <= 0) {
					bossWin = true;
				}else if(BossFactory.boss.getHealth() <= 0) {
					playerWin = true;
				}
			}while(!playerWin && !bossWin);
		}else {
			do {
				System.out.println("Monster turn");
				selectDefensiveItem();
				bossTurn();
				
				PlayerFactory.player.reset();
				playerTurn();
				
				if(PlayerFactory.player.getHealth() <= 0) {
					bossWin = true;
				}else if(BossFactory.boss.getHealth() <= 0) {
					playerWin = true;
				}
			}while(!playerWin && !bossWin);
		}
		
		if(playerWin) {
			win();
		}else if(bossWin) {
			lose();
		}else {
			tied();
		}
	}
	
	private void playerTurn() {
		System.out.println("Your turn");
		for(int i = 0; i < 25; i++) {
			System.out.print("-");
		}
		System.out.println();
		
		Scanner sc = new Scanner(System.in);
		int opt = -1;
		boolean valid = false;
		
		do {
			System.out.println("1. Pure Attack\n2. Attack with Item\n3. Store Mana");
			System.out.print(">> ");
			
			try {
				opt = sc.nextInt();
				sc.nextLine();
			}catch (InputMismatchException e) {
				System.out.println("Please enter a valid integer");
			}
			
			if(opt == 1 || opt == 2 || opt == 3) {
				valid = true;
			}
		}while(!valid);
		
		switch(opt) {
			case 1:{
				PlayerFactory.player.attack();
				break;
			}
			case 2:{
				selectAttackItem();
				PlayerFactory.player.attack();
				break;
			}
			case 3:{
				storeMana();
				break;
			}
		}
		
		MainMenu.confirm();
	}
	
	private void storeMana() {
		System.out.println("\nStoring mana...");
		int mana = PlayerFactory.player.getMana();
		mana += 10;
		PlayerFactory.player.setMana(mana);
		System.out.println("Added 10 mana");
	}

	private Item getAttackItem(String id) {
		for(Vector<Item> i : offenseAndSpell) {
			for(Item j : i) {
				if(id.equals(j.getId())) {
					return j;
				}
			}
		}
		return null;
	}
	
	private void selectAttackItem() {
		System.out.println();
		offenseAndSpell = new Vector<>();
		
		Vector<Item> offense = PlayerFactory.player.getOffensiveItem();
		Vector<Item> spell = PlayerFactory.player.getSpellItem();	
		
		if(!offense.isEmpty()) {
			offenseAndSpell.add(offense);
		}
		
		if(!spell.isEmpty()) {
			offenseAndSpell.add(spell);
		}
	
		Scanner sc = new Scanner(System.in);
		String id;
		
		if(offenseAndSpell.isEmpty()) {
			System.out.println("Item empty. Proceed with base attack");
			MainMenu.confirm();
			return;
		}
		
		System.out.println("ID \t Name \t\t\tType \t\tPrice \t Damage \tMana Usage/Usage Left");
		for(int i = 0; i < 95; i++) {
			System.out.print("-");
		}
		System.out.println();
		for(Vector<Item> i : offenseAndSpell) {
			for(Item j : i) {
				System.out.println(j.toString());
			}
		}
		for(int i = 0; i < 95; i++) {
			System.out.print("-");
		}
		System.out.println();
		
		Item item;
		do {
			System.out.print("Select item (type its ID | case sensitive): ");
			id = sc.nextLine();
			
			item = getAttackItem(id);
			
			if(item == null) {
				System.out.println("Item not found. Please try again\n");
			}
		}while(item == null);
		
		PlayerFactory.player.equip(item);
	}
	
	private Item getDefensive(String id) {
		for(Item i : def) {
			if(id.equals(i.getId())) {
				return i;
			}
		}
		return null;
	}
	
	private void selectDefensiveItem() {
		def = PlayerFactory.player.getDefensiveItem();
		
		Scanner sc = new Scanner(System.in);
		String id, confirm;
		
		if(def.isEmpty()) {
			return;
		}
		
		System.out.print("Equip defensive item (Yes/No | case insensitive): ");
		confirm = sc.nextLine();
		
		if(confirm.equalsIgnoreCase("no")) {
			System.out.println();
			return;
		}
		
		System.out.println("\nID \t Name \t\t\tType \t\tPrice \t Deflect \tUsage Left");
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
		for(Item i : def) {
			System.out.println(i.toString());
		}
		for(int i = 0; i < 85; i++) {
			System.out.print("-");
		}
		System.out.println();
		
		System.out.print("Select item (type its ID | case sensitive): ");
		id = sc.nextLine();
		
		Item def = getDefensive(id);
		
		if(def == null) {
			System.out.println("Item not found! No item equipped\n");
			return;
		}
		
		PlayerFactory.player.equip(def);
	}
	
	private void bossTurn() {
		BossFactory.boss.attack();
		MainMenu.confirm();
	}
}
