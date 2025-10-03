package defaultconstructor;

public class Login { 
	int a;
	int b;
	Login(){
		int a =10;
		int b = 20;
		System.out.println(a*b);
	}

	public static void main(String[] args) {
		Login k = new Login();

	}

}
