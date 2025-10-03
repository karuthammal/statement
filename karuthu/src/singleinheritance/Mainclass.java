package singleinheritance;
class Parent {
	void money() {
		System.out.println("This is a money");
	}
	
}
class Child extends Parent{
	void examfees() {
		System.out.println("This is useful on examfees ");
	}
	
}

public class Mainclass {

	public static void main(String[] args) {
		Child g = new Child();
		g.money();
		g.examfees();
	}

}
