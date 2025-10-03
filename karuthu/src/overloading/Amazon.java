package overloading;

public class Amazon {
	public void Login(String name,int price) {
		System.out.println("name :"+name);
		System.out.println("price :"+price);
	}
	public void Login(String email,String address) {
		System.out.println("email :"+email);
		System.out.println("address :"+address);
		
		
	}

	public static void main(String[] args) {
		Amazon k = new Amazon();
		k.Login("karuthu", 900);
		k.Login("karuthu8667","kovilstreet");

	}

}
