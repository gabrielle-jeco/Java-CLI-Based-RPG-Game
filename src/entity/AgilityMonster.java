package entity;

import java.util.Random;

import collections.BossFactory;
import collections.PlayerFactory;
import interfaces.Attack;
import main.MainMenu;

public class AgilityMonster extends Entity {

	private int crit;
	Random rand;
	
	public AgilityMonster(String name, int health, int dmg) {
		super(name, health, dmg);
		this.setCrit();
	}
	
	public AgilityMonster() {
		
	}

	private void setCrit() {
		rand = new Random();
		this.crit = (rand.nextInt(3)) + 1;
	}
	
	private void setCrit(int crit) {
		this.crit = crit;
	}
	
	public int getCrit() {
		return this.crit;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return super.getName() + " " + super.getHealth() + " " + super.getDmg() + " " + this.crit;
	}

	@Override
	public void attack() {
		// TODO Auto-generated method stub
		System.out.println(super.getName()+" is attacking with a critical damage of"+(super.getDmg()*this.crit));
	
		PlayerFactory.player.takeDmg(super.getDmg()*this.crit);
		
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

	public void copy(Entity boss) {
		super.setName(boss.getName());
		super.setHealth(boss.getHealth());
		super.setDmg(boss.getDmg());
		this.setCrit(boss.getCrit());
	}
	
	@Override
	public int getArmor() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getAddDmg() {
		// TODO Auto-generated method stub
		return 0;
	}
}
