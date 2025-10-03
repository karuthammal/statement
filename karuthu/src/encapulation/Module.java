package encapulation;

public class Module {
	private String name;
	private int mark;
	
	public String getName() {
		return name;
		
	}
	public void setName(String name) {
		this.name=name;
	}
	public int getmark() {
		return mark;
	}
	public void setMark(int mark) {
		this.mark=mark;
	}

	public static void main(String[] args) {
		Module f = new Module();
		f.setName("Karuthammal");
		f.setMark(90);
		
		System.out.println("f.setName :"+f.getName());
		System.out.println("f.setmark :"+f.getmark());
		

	}

}
