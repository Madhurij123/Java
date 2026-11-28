//Bounded Generic Type

import java.util.ArrayList;

class Box1<T extends Number>
{
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}
	
	
}
public class Program3 {

	public static void main(String[] args) {

		Box1<Integer> b = new Box1<Integer>();
		b.setObj(10);
		System.out.println(b.getObj());
		
		Box1<Number> b1 = new Box1<Number>();
		b1.setObj(10.33);
		System.out.println(b1.getObj());
		
		//Box1<Number> b2 = new Box1<Number>(); String is not number
		//b2.setObj("abc");
		//System.out.println(b2.getObj());
		
		ArrayList<Number> list = new ArrayList<Number>();
		//list.add("abc");
		list.add(10);
		list.add(10.2f);
		list.add(10.22);
		
		for(Number obj : list)
		{
			System.out.println(obj);
		}
	}

}
