import java.util.ArrayList;
import java.util.List;

class Box
{
	private Object obj;

	public Object getObj() {
		return obj;
	}

	public void setObj(Object obj) {
		this.obj = obj;
	}
	
}
public class Program1 {

	public static void main1(String[] args)
	{
		Box b = new Box();
		b.setObj(20);
		Integer i1 = (Integer) b.getObj();  //Downcasting is Mandatory when use object classs
		System.out.println(i1);
	}
	//Error occured..checked at runtime..Downcasting is fail..
	public static void main2(String[] args)
	{
		Box b = new Box();
		b.setObj("20");    //Type checking is done at runtime //not a safe type
		Integer i1 = (Integer) b.getObj();  //Downcasting is Mandatory when use object classs
		System.out.println(i1);
	}
	public static void main3(String[] args)
	{
		Box b = new Box();
		b.setObj("abc");
		String s = (String) b.getObj();  //Downcasting is Mandatory when use object classs
		System.out.println(s);
	}
	public static void main(String[] args)
	{
		List list = new ArrayList();
		list.add(10);
		list.add(20);
		list.add(30);
		list.add("50");
		
		for(Object obj : list)
		{
			Integer i = (Integer) obj; //Checking error at runtime
			System.out.println(obj);
		}
	}
}
