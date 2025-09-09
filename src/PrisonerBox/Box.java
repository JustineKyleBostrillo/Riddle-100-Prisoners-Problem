package PrisonerBox;

public class Box {
	private int boxNumber;
	private int insideNumber;
	
	public Box(int boxNumber, int insideNumber) {
		this.boxNumber = boxNumber;
		this.insideNumber = insideNumber;
	}
	
	public Box(int boxNumber) {
		this.boxNumber = boxNumber;
	}
	
	public Box() {
		this.boxNumber = -1;
		this.insideNumber = -1;
	}
	
	public void setBoxNum(int number) {
		this.insideNumber = number;
	}
	
	public int openBox() {
		return this.insideNumber;
	}
	
	public int getBoxNumber() {
		return this.boxNumber;
	}
	
	@Override
	public String toString() {
		return("Box Number: " + this.boxNumber + "\nInside Number: " + this.insideNumber);
	}
	
	
}
