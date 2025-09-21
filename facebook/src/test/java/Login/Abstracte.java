package Login;

abstract  class Abstracte 
{
	public abstract void m1();
	public abstract void m2();	
	}

	abstract class Child extends Abstracte
	{
		public void m1()
		{
			System.out.println("Hello i am m1");
		}
	}

	 class SubChild extends Child
	{
		public void m2()
		{
			System.out.println("hello i am m2");
		}
		
		public static void main(String[] args)
		{
			Abstracte to=new SubChild();
			to.m2();
		}
}
