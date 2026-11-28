
/*public class Program6 {

	public static void swap(Object a, Object b)
	{
		Object temp = a;
		a = b;
		b = temp;
		System.out.println("Inside swap():"+a+" "+b);
	}
	public static void main(String[] args) {

		Integer i1 = 10;
		Integer i2 = 20;
		swap(i1, i2);
		
		Double d1 = 10.1;
		String d2 = "abc";
		swap(d1, d2);
	}

}*/

public class Program6 {

	public static<T> void swap(T a, T b)
	{
		T temp = a;
		a = b;
		b = temp;
		System.out.println("Inside swap():"+a+" "+b);
	}
	public static void main(String[] args) {

		Integer i1 = 10;
		Integer i2 = 20;
		swap(i1, i2);
		
		Double d1 = 10.1;
		String d2 = "abc";
		swap(d1, d2);
	}

}

