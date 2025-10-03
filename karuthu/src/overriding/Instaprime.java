package overriding;

public class Instaprime {
	public void search(String address,int mark) {
		System.out.println("address :"+address);
		System.out.println("mark :"+mark);
	}

	public static void main(String[] args) {
		Instaprime g = new Instaprime();
		g.search("kovil street",90);
		
		Insta f = new Insta();
		f.search("karuthammal",20);
	}

}
