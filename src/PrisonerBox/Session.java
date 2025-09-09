package PrisonerBox;
import java.util.*;

public class Session {
	private int number;
	private int penalty;
	private int numberOfPrisonerThatPassed = 0;
	private boolean isLost = false;
	
	ArrayList<Box> boxes = new ArrayList<Box>();
	Stack<Prisoner> prisoners = new Stack<Prisoner>();
	
	public Session() {
		this.number = 100;
		this.penalty = this.number / 2;
	}
	
	public Session(int number) {
		this.number = number;
		this.penalty = number / 2;
	}
	
	private void numberBoxes() {
		for(int i = 1; i <= this.number; i++) {
			Box box = new Box(i, -1);
			
			this.boxes.add(box);
		}
	}
	
	private void numberPrisoner() {
		for(int i = 1; i <= this.number; i++) {
			Prisoner prisoner = new Prisoner(i);
			
			this.prisoners.add(prisoner);
		}
	}
	
	private void fillBoxes() {
		ArrayList<Box> tempBox = new ArrayList<Box>();
		
		Random random = new Random();
		
		for(int i = 1; i <= this.number; i++) {
			int selectedIndex = random.nextInt(this.boxes.size());
			Box selectedBox = this.boxes.remove(selectedIndex);
			selectedBox.setBoxNum(i);
			tempBox.add(selectedBox);
			
		}
		
		this.boxes = tempBox;
	}
	
	private void solutionPlay(Prisoner prisoner) {
		int numOfBoxesOpened = 0;
		int prisonerNum = prisoner.getPrisonerNum();
		int numOfOpenedBox;
		int i = 0;
		
		Box selectedBox = this.boxes.get(i);
		
		while(selectedBox.getBoxNumber() != prisonerNum) {
			i++;
			selectedBox = this.boxes.get(i);
		}
		
		//Start
		while(numOfBoxesOpened <= this.penalty) {
			numOfOpenedBox = selectedBox.openBox();
			System.out.print("(P" + prisonerNum + ") " + "(" + selectedBox.getBoxNumber() + "[" + numOfOpenedBox + "]" + ") -> ");
			if(numOfOpenedBox == prisonerNum) {
				numberOfPrisonerThatPassed++;
				System.out.print("Passed! Boxes Opened: " + numOfBoxesOpened + "\n");
				System.out.println("Prisoner " + prisonerNum + " Has Passed. The Total Now Is " + numberOfPrisonerThatPassed);
				break;
			} else {
				numOfBoxesOpened++;
				i = 0;
				selectedBox = this.boxes.get(i);
				while(numOfOpenedBox != selectedBox.getBoxNumber()) {
					i++;
					selectedBox = this.boxes.get(i);
				}	
			}
			if(numOfBoxesOpened >= this.penalty) {
				this.isLost = true;
			}
		}
	}
	
	public void playSession() {
		this.numberBoxes();
		this.numberPrisoner();
		this.fillBoxes();
		
		while(!this.prisoners.isEmpty()) {
			if(isLost) {
				System.out.println("\nPrisoner Failed!");
				break;
			}
			Prisoner currentPrisoner = this.prisoners.pop();
			this.solutionPlay(currentPrisoner);
		}
	}
}
