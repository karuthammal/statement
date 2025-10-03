package nestedif;

public class Control {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int c = 40;
		if(a<b) {
			System.out.println(" b is greater");
		}
		if(b<c) {
			System.out.println("c is greater");
		}
		else {
			System.out.println("a is greater");
		}
	}

}
