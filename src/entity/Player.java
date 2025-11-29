package entity;

import java.util.Vector;

import collections.BossFactory;
import collections.ItemFactory;
import collections.PlayerFactory;
import interfaces.Attack;
import interfaces.EquipItem;
import item.*;
import main.*;
import game.*;

public class Player extends Entity implements EquipItem {

	private String password;
	private int money;
	private int mana;
	private Vector<Vector<Item>> playerItems;
	private Item equippedItem;
	private int additionalDamage;
	private int armor;
	
	public Player(String emails, String password, int money, int health, int mana, String item) {
		super(emails, health, 30);
		
		this.playerItems = new Vector<>();
		
		this.setPassword(password);
		this.setMoney(money);
		this.setMana(mana);
		this.parseItem(item);
		this.setAdditionalDmg(0);
		this.setArmor(0);
	}
	
	public Player(String emails, String password, int money, int health, int mana) {
		super(emails, health, 30);
		
		this.playerItems = new Vector<>();
		
		this.setPassword(password);
		this.setMoney(money);
		this.setMana(mana);
		this.parseItem(new String());
		this.setAdditionalDmg(0);
		this.setArmor(0);
	}
	
	public Player() {
		
	}
	
	public void reset() {
		this.setAdditionalDmg(0);
		this.setArmor(0);
	}
	
	private Item setItem(String id) {
		for(Vector<Item> i : ItemFactory.itemList) {
			for(Item j : i) {
				if(id.equals(j.getId())) {
					return j;
				}
			}
		}
		return null;
	}
	
	private void parseItem(String item) {
		Vector<Item> offensive = new Vector<>();
		Vector<Item> defensive = new Vector<>();
		Vector<Item> spell = new Vector<>();
		Item playerItem;
		Item temp;
		
		String[] line = item.split("-");
		for(String i : line) {
			String[] items = i.split("@");
			
			temp = setItem(items[0]);
			
			if(temp != null) {
				switch(temp.getType()) {
					case "offensive":{
						playerItem = new Offensive();
						playerItem.copy(temp);
						playerItem.setUsage(Integer.valueOf(items[1]));
						offensive.add(playerItem);
						break;
					}
					case "defensive":{
						playerItem = new Defensive();
						playerItem.copy(temp);
						playerItem.setUsage(Integer.valueOf(items[1]));
						defensive.add(playerItem);
						break;
					}
					case "spell":{
						playerItem = new Spell();
						playerItem.copy(temp);
						playerItem.setMana(Integer.valueOf(items[1]));
						spell.add(playerItem);
						break;
					}
				}
			}
		}
		
		this.playerItems.add(offensive);
		this.playerItems.add(defensive);
		this.playerItems.add(spell);
	}
	
	private void setPassword(String password) {
		this.password = password;
	}
	
	public void setMoney(int money) {
		this.money = money;
	}
	
	public void setMana(int mana) {
		this.mana = mana;
	}
	
	public String getName() {
		return super.getName();
	}
	
	public String getPassword() {
		return this.password;
	}
	
	public int getMoney() {
		return this.money;
	}
	
	public int getHealth() {
		return super.getHealth();
	}
	
	public int getDmg() {
		return super.getDmg();
	}
	
	public int getMana() {
		return this.mana;
	}
	
	public Vector<Item> getOffensiveItem() {
		return this.playerItems.get(0);
	}
	
	public Vector<Item> getDefensiveItem() {
		return this.playerItems.get(1);
	}
	
	public Vector<Item> getSpellItem() {
		return this.playerItems.get(2);
	}
	
	public Vector<Vector<Item>> getAllItem(){
		return this.playerItems;
	}
	
	public void setAdditionalDmg(int dmg) {
		this.additionalDamage = dmg;
	}
	
	public void setArmor(int armor) {
		this.armor = armor;
	}
	
	public String writePlayer() {
		if(this.playerItems.get(0).isEmpty() && this.playerItems.get(1).isEmpty() && this.playerItems.get(2).isEmpty()) {
			return super.getName() + "#"
					+ this.password + "#"
					+ this.money + "#"
					+ super.getHealth() + "#"
					+ this.mana + "#";
		}else {
			String items = "";
			for(Vector<Item> i : this.playerItems) {
				if(i.isEmpty()) {
					continue;
				}
				for(Item j : i) {
					items += j.playerItems() + "-";
				}
			}
			
			return super.getName() + "#"
					+ this.password + "#"
					+ this.money + "#"
					+ super.getHealth() + "#"
					+ this.mana + "#"
					+ items;
		}
	}
	
	@Override
	public String toString() {
		return "Player Information "+super.getName() + "\n" +
				"Money \t\t: "+this.money + "\n" +
				"Health \t\t: "+super.getHealth() + "\n" +
				"Base damage \t: "+super.getDmg() + "\n" +
				"Mana \t\t: "+this.mana;
	}

	@Override
	public void equip(Item item) {
		// TODO Auto-generated method stub
		int usage, itemMana, playerMana, damage, armor;
		
		if(item.getType().equalsIgnoreCase("offensive")) {
			this.equippedItem = new Offensive();
			this.equippedItem.copy(item);
			
			usage = item.getUsage();
			usage--;
			item.setUsage(usage);
			
			this.setAdditionalDmg(item.getAddDmg());
			
			System.out.println("\n"+item.getName()+" is equipped");
			System.out.println(item.getName()+" is used. There is "+item.getUsage()+" times left to use this item");
		}else if(item.getType().equalsIgnoreCase("defensive")) {
			this.equippedItem = new Defensive();
			this.equippedItem.copy(item);
			
			usage = item.getUsage();
			usage--;
			item.setUsage(usage);
			
			this.setArmor(item.getDeflect());
			
			System.out.println("\n"+item.getName()+" is equipped");
			System.out.println(item.getName()+" is used. There is "+item.getUsage()+" times left to use this item\n");
		}else {
			this.equippedItem = new Spell();
			this.equippedItem.copy(item);
			
			itemMana = item.getMana();
			playerMana = this.getMana();
			
			if(playerMana < itemMana) {
				System.out.println("Not enough mana");
				return;
			}
			
			playerMana -= itemMana;
			this.setMana(playerMana);
			
			this.setAdditionalDmg(item.getAddDmg());
			
			System.out.println("\n"+item.getName()+" is equipped");
			System.out.println(item.getName()+" is used. "+item.getMana()+" mana consumed");
		}
		
		
		if(item.getUsage() == 0) {
			for(Vector<Item> i : PlayerFactory.player.playerItems) {
				for(Item j : i) {
					if(j.equals(item)) {
						i.remove(item);
						return;
					}
				}
			}
		}
	}

	@Override
	public void attack() {
		// TODO Auto-generated method stub
		System.out.println("\nAttacking "+BossFactory.boss.getName()+"...");
		
		if(this.additionalDamage != 0) {
			System.out.println("Using item "+equippedItem.getName()+" gained "+this.additionalDamage+" damage");
		}

		BossFactory.boss.takeDmg(super.getDmg()+this.additionalDamage);
		
		System.out.println("\nMonster information");
		System.out.println("Name\t: "+BossFactory.boss.getName());
		System.out.println("Health\t: "+BossFactory.boss.getHealth());
		System.out.println("Damage\t: "+BossFactory.boss.getDmg());
	}

	@Override
	public void takeDmg(int dmg) {
		// TODO Auto-generated method stub
		int health = super.getHealth();
		health -= (dmg-this.armor);
		super.setHealth(health);
		
		System.out.println("Received damage "+dmg);
		
		if(this.getArmor() != 0) {
			System.out.println(this.getArmor()+" damage deflected using "+equippedItem.getName());
		}
	}

	@Override
	public int getArmor() {
		// TODO Auto-generated method stub
		return this.armor;
	}

	@Override
	public int getCrit() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getAddDmg() {
		// TODO Auto-generated method stub
		return this.additionalDamage;
	}

	@Override
	public void copy(Entity entity) {
		// TODO Auto-generated method stub
		
	}
}
