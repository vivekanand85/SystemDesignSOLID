package systemdesig;

import java.awt.KeyboardFocusManager;

interface  keyBoard {
	void type();
}
class WiredKeyBoard implements keyBoard{
	public void type() {
		System.out.println("wiredKeyboard");
	}
}
class wirelessKeyBoard implements keyBoard{
	public void type() {
		//
	}
}
class Computer{
	keyBoard board;
	Computer(keyBoard board){
		this.board=board;
	}
}

public class DependencyInversionP {
	public static void main(String[]args) {
		keyBoard kb=new WiredKeyBoard();
		Computer computer=new Computer(kb);
		kb.type();
		
	}
}
