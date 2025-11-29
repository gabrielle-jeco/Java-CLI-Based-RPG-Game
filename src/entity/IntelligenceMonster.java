package entity;

import java.util.Random;

import collections.PlayerFactory;
import interfaces.Attack;
import main.MainMenu;

public class IntelligenceMonster extends Entity {
	
	private int additionalDmg;
	Random rand;

	public IntelligenceMonster(String name, int health, int dmg) {
		super(name, health, dmg);
	}
	
	public IntelligenceMonster() {
		
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.getName() + " " + super.getHealth() + " " + super.getDmg();  
	}

	public void copy(Entity boss) {
		super.setName(boss.getName());
		super.setHealth(boss.getHealth());
		super.setDmg(boss.getDmg());
	}
	
	@Override
	public void attack() {
		// TODO Auto-generated method stub
		rand = new Random();
		this.additionalDmg = rand.nextInt(20)+30;

		System.out.println(super.getName()+" is attacking with its base damage of "+super.getDmg());
		System.out.println(super.getName()+" is an intelligence hero, using skill gave bonus damage "+this.additionalDmg);

		PlayerFactory.player.takeDmg(super.getDmg()+this.additionalDmg);
		
		System.out.println("\nPlayer information");
		System.out.println("Health\t: "+PlayerFactory.player.getHealth());
		System.out.println("Damage\t: "+PlayerFactory.player.getDmg());
		System.out.println("Mana\t: "+PlayerFactory.player.getMana());
	}

	@Override
	public void takeDmg(int dmg) {
		// TODO Auto-generated method stub
		int health = super.getHealth();
		health -= dmg;
		super.setHealth(health);
		
		System.out.println(super.getName()+" got "+dmg+" damage");
	}

	@Override
	public int getArmor() {
		// TODO Auto-generated method stub
		return 0;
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
