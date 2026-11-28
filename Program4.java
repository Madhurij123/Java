//for the unbounded ,upper & lower we cannot use extends keyword
//not use setter method
class Box2<T>
{
	private T obj;

	public T getObj() {
		return obj;
	}

	public void setObj(T obj) {
		this.obj = obj;
	}

	
	
	
}
public class Program4 {

	//Unbounded Generic type Reference
	public static void main1(String[] args) {

		Box2<?> b;   //by default return type ---Object----------- 
		b = new Box2<Integer>();
		b = new Box2<String>();
		b = new Box2<Double>();
		b = new Box2<Character>();

		
		//b.setObj(10);
		//System.out.println(b.getObj());
	}

	//Upper Generic type Reference
		public static void main3(String[] args) {

			Box2<? extends Number> b;   //by default return type ---Number----------- 
			b = new Box2<Integer>();
			//b = new Box2<String>(); error not a sub class of number
			b = new Box2<Double>();
			//b = new Box2<Character>(); //error

			
			//b.setObj(10);
			//System.out.println(b.getObj());
		}
		//lower bounded Generic type Reference
		public static void main4(String[] args) {

			Box2<? super Number> b;   //by default return type ---Object----------- 
			//b = new Box2<Integer>();
			//b = new Box2<String>();
			//b = new Box2<Double>();
			//b = new Box2<Character>();
			b = new Box2<Number>();
			b = new Box2<Object>();

			
			//b.setObj(10);
			//System.out.println(b.getObj());
		}
		public static void printAnyBox(Box2<?> b1)
		{
			//Object b7 = b1.getObj();
			System.out.println(b1.getObj());
		}
		public static void printNumberBox(Box2<? extends Number> b1)
		{
			//Object b7 = b1.getObj();
			Number n1 = b1.getObj();
			System.out.println(n1);
		}
		public static void printObjectBox(Box2<? super Number> b1)
		{
			//Object b7 = b1.getObj();
			Object n1 = b1.getObj();
			System.out.println(n1);
		}
		
		
		public static void main(String[] args)
		{
			Box2<Integer> b1= new Box2<Integer>();
			b1.setObj(10);
			
			Box2<String> b2= new Box2<String>();
			b2.setObj("abc");
			
			Box2<Number> b3= new Box2<Number>();
			b3.setObj(11.22);
			
			Box2<Object> b4= new Box2<Object>();
			b4.setObj(new Object());
			
			printAnyBox(b1);
			printAnyBox(b2);
			printAnyBox(b3);
			printAnyBox(b4);
			
			System.out.println();
			
			printNumberBox(b1);
			//printNumberBox(b2); ------error: string
			printNumberBox(b3);
			//printNumberBox(b4);-----------error:object
			System.out.println();

			//printObjectBox(b1);
			//printObjectBox(b2);
			printObjectBox(b3);
			printObjectBox(b4);
		}


}
