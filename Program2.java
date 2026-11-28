import java.util.ArrayList;

import com.sun.tools.javac.util.List;

class Box<T>
{
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj= obj;
	}
	
}
public class Program2 {

	public static void main(String[] args)
	{
		Box b = new Box();    //Generics used for type checking at comiple time
		b.setObj(10);         //is used for same logic for differnet datatype     
		System.out.println(b.getObj()); //used for type safety
		
		Box b1 = new Box();
		b1.setObj(102);
		Integer i1 =(Integer) b1.getObj();
		System.out.println(i1);
		
		Box b2 = new Box();
		b2.setObj("abc");
		String i2 =(String) b2.getObj();
		System.out.println(i2);
		
		/*Box b3 = new Box();
		b3.setObj((10.2));  //Boxing
		double c = (double) b3.getObj();
		System.out.println(c);*/
		
		Box<Integer> b5 = new Box<Integer>();
		b5.setObj(102);
		Integer i6 =(Integer) b5.getObj();
		System.out.println(i6);
		
		
		Box<String> b6 = new Box<String>();
		b6.setObj("abc");
		// s1 =(Integer) b5.getObj();
		System.out.println(b6.getObj());
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(50);
		
		for(Integer obj : list)
		{
			System.out.println(obj);
		}
		
		ArrayList<Object> list1 = new ArrayList<Object>();
		list1.add(10);
		list1.add(20);
		list1.add(50);
		list1.add("abc");
		list1.add(50.33);

		for(Object obj1 : list1)
		{
			System.out.println(obj1);
		}
		
	}
}
