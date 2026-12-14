package String;
interface Dogs{
	default void m1() {
		System.out.println("this is the dog");
	}
	
}
public class animal implements Dogs {
	
	// and the 'this' keyword to initialize an object's variable.
	String name;
	
	animal(){
		this.name="tiger";
		System.out.println(name);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Dogs a = new animal();
		a.m1();
	}

}
