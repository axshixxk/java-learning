abstract class pay{
	abstract void paym();
}
class me extends pay{
	void paym(){
		System.out.println("HI");
	}
}
class you extends pay{
	void paym() {
		System.out.println("Hello");
	}
}
public class Oop {
	public static void main(String[] args) {
		me m=new me();
		m.paym();
		you y=new you();
		y.paym();
		
	}
}