
public class Program5 {
	// till java 1.4
	public static void printObjectArray(Object[] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			Integer s = (Integer) arr[i];
			System.out.println(arr[i]);
		}
	}
	//java 1.5 & above
	public static<T> void printTypedArray(T[] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			T ele = arr[i];
			System.out.println(ele);
		}
	}
	
	public static<T extends Number> void printNumberArray(T[] arr)
	{
		for(int i = 0; i < arr.length; i++)
		{
			T ele = arr[i];
			System.out.println(ele);
		}
	}
	public static void main(String[] args)
	{
		//Object[] arr = {10, 20, "abc", 10.33};
	    //Integer[] arr = {10, 20, 30};
		//Program5.printObjectArray(arr);
		
		/*Integer[] i1 = {10, 20, 30};
		Program5.printTypedArray(i1);
		
		String[] s1 = {"10", "20", "30"};
		Program5.printTypedArray(s1);
		
		Number[] n1 = {10, 20, 30,11.22};
		Program5.printTypedArray(n1);
		
		Object[] a1 = {10, 20, 30,11.22,"asdh"};
		Program5.printTypedArray(a1);*/
		
		Integer[] i1 = {10, 20, 30};
		Program5.printNumberArray(i1);
		
		//String[] s1 = {"10", "20", "30"};
		//Program5.printNumberArray(s1);
		
		Number[] n1 = {10, 20, 30,11.22};
		Program5.printNumberArray(n1);
		
		//Object[] a1 = {10, 20, 30,11.22,"asdh"};
		//Program5.printNumberArray(a1);
		
	}
}
