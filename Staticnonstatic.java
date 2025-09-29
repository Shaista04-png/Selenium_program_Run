package javapractice;

public class Staticnonstatic {
	static void add()
	{
		System.out.println("test");
	}
	void addtest()
	{
		System.out.println("test");
	}

	public static void main(String[] args) {
		add();
		
		Nonstatic t2 = new Nonstatic();
		t2.add();

	}
	
	
}
