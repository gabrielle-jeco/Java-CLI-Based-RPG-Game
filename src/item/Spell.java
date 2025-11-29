package item;

public class Spell extends Item {
	
	private String type;
	private int addDmg;
	private int mana;

	public Spell(String id, String name, String type, int price, int addDmg, int mana) {
		super(id, name, price);
		// TODO Auto-generated constructor stub
		this.setType(type);
		this.setAddDmg(addDmg);
		this.setMana(mana);
	}

	public Spell() {
		
	}
	
	private void setType(String type) {
		this.type = type;
	}
	
	public void setAddDmg(int addDmg) {
		this.addDmg = addDmg;
	}
	
	@Override
	public void setMana(int mana) {
		this.mana = mana;
	}
	
	@Override
	public String getType() {
		return this.type;
	}
	
	public int getAddDmg() {
		return this.addDmg;
	}
	
	public int getMana() {
		return this.mana;
	}
	
	@Override
	public String toString() {
		return super.getId() + "\t "
				+ super.getName() + "    \t"
				+ this.type + "\t\t"
				+ super.getPrice() + "\t "
				+ this.getAddDmg() + "\t\t"
				+ this.getMana();
	}

	@Override
	public void setUsage(int usage) {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public int getUsage() {
		// TODO Auto-generated method stub
		return this.mana;
	}
	
	@Override
	public int getDeflect() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public String playerItems() {
		// TODO Auto-generated method stub
		return super.getId() + "@" + this.mana;
	}
	
	@Override
	public void copy(Item item) {
		// TODO Auto-generated method stub
		super.setId(item.getId());
		super.setName(item.getName());
		super.setPrice(item.getPrice());
		this.setType(item.getType());
		this.setAddDmg(item.getAddDmg());
		this.setMana(item.getMana());
	}
}
