package nullconstructor;

public class Null {
	String a;
	int b;
	Null(String a,int b){
		String a = "null";
		int b = 0;
		System.out.println("This is copied");
	}

	public static void main(String[] args) {
		Null f = new Null("null",0);
		

	}

}
