package facebook;

public class Cons {
	String name;
	int rollno;
	String Add;
	Cons(String fname, int number, String city)
	{
		name=fname;
		rollno=number;
		Add=city;
		System.out.println("hi i am constructor");
		
	}

	public static void main(String[] args) {
		Cons s1=new Cons("Mohan",102,"bhopal");
		Cons s2=new Cons("rohit",104,"patna");
		System.out.println(s1.name + " " + s1.rollno + " " + s1.Add);
		System.out.println(s2.name + " " + s2.rollno + " " + s2.Add);

	}

}
