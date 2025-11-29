package item;

public class Offensive extends Item {
	
	private String type;
	private int addDmg;
	private int usage;

	public Offensive(String id, String name, String type, int price, int addDmg, int usage) {
		super(id, name, price);
		// TODO Auto-generated constructor stub
		this.setType(type);
		this.setAddDmg(addDmg);
		this.setUsage(usage);
	}
	
	public Offensive() {
		
	}

	private void setType(String type) {
		this.type = type;
	}
	
	public void setAddDmg(int addDmg) {
		this.addDmg = addDmg;
	}
	
	@Override
	public void setUsage(int usage) {
		this.usage = usage;
	}
	
	@Override
	public String getType() {
		return this.type;
	}
	
	public int getAddDmg() {
		return this.addDmg;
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
				+ this.getAddDmg() + "\t\t"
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
	public int getDeflect() {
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
		this.setAddDmg(item.getAddDmg());
		this.setUsage(item.getUsage());
	}
}
