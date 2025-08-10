package logic;

public class UnitCard {
	private String name;
	private int bloodCost;
	private int power;
	private int health;
	private String flavorText;

	public String toString() {
		return this.getName() + " (POW: " + this.getPower() + ", HP: " + this.getHealth() + ")";
	}
	
	public UnitCard(String name, int bloodCost, int power, int health, String flavorText) {
        this.setName(name);
        this.setBloodCost(bloodCost);
        this.setPower(power);
        this.setHealth(health);
        this.setFlavorText(flavorText);
	}
	
	public void setName(String name) {
		if(name.isBlank()) {
			this.name = "Creature";
		}
		else {
			this.name = name;
		}
	}
	
	public String getName() {
		return name;
	}
	
	public void setBloodCost(int bloodCost) {
		if(bloodCost < 0) {
			this.bloodCost = 0;
		}
		else {
			this.bloodCost = bloodCost;
		}
	}
	
	public int getBloodCost() {
		return bloodCost;
	}
	
	public void setPower(int power) {
		if(power < 0) {
			this.power = 0;
		}
		else {
			this.power = power;
		}
	}
	
	public int getPower() {
		return power;
	}
	
	public void setHealth(int health) {
		if(health < 1) {
			this.health = 1;
		}
		else {
			this.health = health;
		}
	}
	
	public int getHealth() {
		return health;
	}
	
	public void setFlavorText(String flavorText) {
		this.flavorText = flavorText;
	}
	
	public String getFlavorText() {
		return flavorText;
	}
	
	public boolean equals(UnitCard other) {
		if(name == other.getName()) {
			return true;
		}
		else {
			return false;
		}
	}
}
