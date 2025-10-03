package hierarchialinheritance;
class parents{
	void walk() {
		System.out.println("This is walking");
	}
}
class oviya extends parents{
	void smile() {
		System.out.println("This is smile");
	}
}
class Shena extends parents{
	void cry() {
		System.out.println("This is cry");
	}
}


public class Mainclass {

	public static void main(String[] args) {
		oviya p = new oviya();
		p.walk();
		p.smile();
		Shena h = new Shena();
		h.walk();
		h.cry();
		
	}

}
