package Java;

 abstract class Parent {

	 Parent(){
		 System.out.println("parent constructor");
	 }
	String s = "black";
	
	void test()
	{
	System.out.println("parent class");	
	}
	
	final static void tester()
	{
	System.out.println("final static method");	
	}
	
	abstract void run();
;	}
