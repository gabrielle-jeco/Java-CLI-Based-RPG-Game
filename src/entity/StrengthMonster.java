package entity;

import java.util.Random;

import collections.PlayerFactory;
import interfaces.Attack;
import main.MainMenu;

public class StrengthMonster extends Entity {

	private int armor;
	Random rand;
	
	public StrengthMonster(String name, int health, int attack) {
		super(name, health, attack);
		this.setArmor();
	}
	
	public StrengthMonster() {
		
	}
	
	private void setArmor() {
		rand = new Random();
		this.armor = (rand.nextInt(21)) + 20;
	}
	
	private void setArmor(int armor) {
		this.armor = armor;
	}

	public int getArmor() {
		return this.armor;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.getName() + " " + super.getHealth() + " " + super.getDmg() + " " + this.armor;
	}

	@Override
	public void attack() {
		// TODO Auto-generated method stub
		System.out.println(super.getName()+" is attacking with its base damage of "+super.getDmg());

		PlayerFactory.player.takeDmg(super.getDmg());
		
		System.out.println("\nPlayer information");
		System.out.println("Health\t: "+PlayerFactory.player.getHealth());
		System.out.println("Damage\t: "+PlayerFactory.player.getDmg());
		System.out.println("Mana\t: "+PlayerFactory.player.getMana());
	}

	@Override
	public void takeDmg(int dmg) {
		// TODO Auto-generated method stub
		int health = super.getHealth();
		health -= (dmg-this.armor);
		super.setHealth(health);
		
		System.out.println(super.getName()+" got "+dmg+" damage");
		System.out.println(super.getName()+" deflected "+this.armor+" damage");
	}
	
	public void copy(Entity boss) {
		super.setName(boss.getName());
		super.setHealth(boss.getHealth());
		super.setDmg(boss.getDmg());
		this.setArmor(boss.getArmor());
	}

	@Override
	public int getCrit() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getAddDmg() {
		// TODO Auto-generated method stub
		return 0;
	}
}
