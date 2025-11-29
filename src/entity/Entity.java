package entity;

import interfaces.Attack;
import interfaces.TakeDamage;

public abstract class Entity implements Attack, TakeDamage {
	
	private String name;
	private int health;
	private int attackDmg;
	
	Entity(String name, int health, int dmg){
		this.setName(name);
		this.setHealth(health);
		this.setDmg(dmg);
	}
	
	Entity(){
		
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setHealth(int health) {
		this.health = health;
	}
	
	public void setDmg(int dmg) {
		this.attackDmg = dmg;
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getHealth() {
		return this.health;
	}
	
	public int getDmg() {
		return this.attackDmg;
	}
	
	public abstract String toString();
	public abstract void copy(Entity entity);
	public abstract int getArmor();
	public abstract int getCrit();
	public abstract int getAddDmg();
}
