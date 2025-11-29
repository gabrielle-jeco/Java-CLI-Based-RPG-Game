package item;

public class Defensive extends Item {
	
	private String type;
	private int deflect;
	private int usage;

	public Defensive(String id, String name, String type, int price, int deflect, int usage) {
		super(id, name, price);
		// TODO Auto-generated constructor stub
		this.setType(type);
		this.setDeflect(deflect);
		this.setUsage(usage);
	}

	public Defensive() {
		
	}
	
	private void setType(String type) {
		this.type = type;
	}
	
	public void setDeflect(int deflect) {
		this.deflect = deflect;
	}
	
	@Override
	public void setUsage(int usage) {
		this.usage = usage;
	}
	
	@Override
	public String getType() {
		return this.type;
	}
	
	public int getDeflect() {
		return this.deflect;
	}
	
	public int getUsage() {
		return this.usage;
	}
	
	@Override
	public String toString() {
		return super.getId() + "\t "
				+ super.getName() + "\t\t"
				+ this.type + "\t"
				+ super.getPrice() + "\t "
				+ this.getDeflect() + "\t\t"
				+ this.getUsage();
	}

	@Override
	public void setMana(int mana) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public int getMana() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int getAddDmg() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String playerItems() {
		// TODO Auto-generated method stub
		return super.getId() + "@" + this.usage;
	}

	@Override
	public void copy(Item item) {
		// TODO Auto-generated method stub
		super.setId(item.getId());
		super.setName(item.getName());
		super.setPrice(item.getPrice());
		this.setType(item.getType());
		this.setDeflect(item.getDeflect());
		this.setUsage(item.getUsage());
	}
}
