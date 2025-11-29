package item;

public abstract class Item {
	private String ID;
	private String name;
	private int price;
	
	protected Item(String id, String name, int price) {
		this.setId(id);
		this.setName(name);
		this.setPrice(price);
	}
	
	protected Item() {
		
	}
	
	protected void setId(String id) {
		this.ID = id;
	}
	
	protected void setName(String name) {
		this.name = name;
	}
	
	protected void setPrice(int price) {
		this.price = price;
	}
	
	public String getId() {
		return this.ID;
	}
	
	public String getName() {
		return this.name;
	}
	
	public int getPrice() {
		return this.price;
	}
	
	public abstract void copy(Item item);
	public abstract String toString();
	public abstract String getType();
	public abstract String playerItems();
	public abstract void setUsage(int usage);
	public abstract int getUsage();
	public abstract void setMana(int mana);
	public abstract int getMana();
	public abstract int getAddDmg();
	public abstract int getDeflect();
}
