package overriding;

public class Insta {
	public void search(String name,int age) {
		System.out.println("name :"+name);
		System.out.println("age :"+age);
	}

	public static void main(String[] args) {
		Insta f = new Insta();
		f.search("karuthammal",20);

	}

}
