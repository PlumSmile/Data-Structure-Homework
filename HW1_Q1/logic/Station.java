package logic;

public class Station{
	private String name;
	private int number;
	
	public Station(String name, int number) {
		this.name = name;
		if(number < 0) {
			this.number = 0;
		}
		else {
			this.number = number;
		}
	}
	
	public void setName(String name){
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	public void setNumber(int number) {
		if(number < 0){
			this.number = 0;
		}
		else {
			this.number = number;
		}
	}
	
	public int getNumber() {
		return number;
	}
}