package javapractice;

public class Nonstatic {
	void add()
	{
	   System.out.println("test");
	}

	public static void main(String[] args) {
		Nonstatic ns = new Nonstatic();
		ns.add();
        
	}

}
