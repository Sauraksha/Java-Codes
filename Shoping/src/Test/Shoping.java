   package Test;

public class Shoping {
	int pid;
	String pname;
	int price;
	Shoping()
	{
		pid=100;
		pname="Book";
		price=2000;
		System.out.println(pid);
		System.out.println(pname);
		System.out.println(price);
	}
	public void addProduct()
	{
		System.out.println("Product is added in cart");
	
	}
	public static void main(String[] args) {
		Shoping s=new Shoping();
		s.addProduct();
	} 
}
