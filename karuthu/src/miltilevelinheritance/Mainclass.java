package miltilevelinheritance;
class Animal{
	void eat() {
		System.out.println("This is a eating");
	}
}
class dog extends Animal{
	void bark() {
		System.out.println("dog bark");
	}
}
class puppy extends dog{
	void weep() {
		System.out.println("puppy weep");
	}
}

public class Mainclass {

	public static void main(String[] args) {
		puppy n = new puppy();
		n.eat();
		n.bark();
		n.weep();

	}

}
