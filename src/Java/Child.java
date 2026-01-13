package Java;

 class Child extends Parent{
   
	 Child(){
		 
		 System.out.println("child constr");
	 }
	String s ="white";
	
	void test()
	{
	System.out.println("child class");	
	
	super.test();
	}
	void color() {
		System.out.println(s);
		System.out.println(super.s);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
 
		Parent p = new Child();
		Child c = new Child();
		c.color();
		c.test();
		p.tester();
		
		
	}
	@Override
	void run() {
		// TODO Auto-generated method stub
		
	}
	
}
