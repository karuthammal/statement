package abstraction;
abstract class Shape {
	abstract void draw();
	{
		System.out.println("This is shape");
		
	}
	
	static class circle extends Shape{
		void draw() {
			System.out.println("This is a draw");
			
		}
	}
	static class rectangle extends Shape{
		void draw() {
			System.out.println("This is a rectangle");
		}
	}

	public static void main(String[] args) {
		Shape v = new circle();
		v.draw();
		Shape g= new rectangle();
		g.draw();

	}

}
