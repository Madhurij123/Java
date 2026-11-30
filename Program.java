import java.util.*;
class Staff
{
	Scanner sc = new Scanner(System.in);

	protected int id;
	protected String name;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void acceptRecord() throws InvalidInputException
	{
		System.out.println("Enter a Id:");
		id = sc.nextInt();
		System.out.println("Enter a NAME:");
		name = sc.next();
	}
	public void displayRecord()
	{
		System.out.println("Id:"+id);
		System.out.println("Name:"+name);
	}
}

class TeachingStaff extends Staff
{
	private int noOfHours;
	private int chargesPerHours;
	
	public TeachingStaff(int id, String name, int n, int c)
	{
		//this.id = id;
		//this.name = name;
		//super();
		setId(id);
		setName(name);
		this.noOfHours = n;
		this.chargesPerHours = c;
	}
	public TeachingStaff() {
		// TODO Auto-generated constructor stub
	}
	public int getNoOfHours() {
		return noOfHours;
	}
	public void setNoOfHours(int noOfHours) throws InvalidInputException{
		if(noOfHours < 0 )
			throw new InvalidInputException("noOfHours", noOfHours);
		this.noOfHours = noOfHours;
	}
	public int getChargesPerHours() {
		return chargesPerHours;
	}
	public void setChargesPerHours(int chargesPerHours) throws InvalidInputException {
		if(chargesPerHours < 0)
			throw new InvalidInputException("chargesPerHours",chargesPerHours);
		this.chargesPerHours = chargesPerHours;
	}
	public void acceptRecord() throws InvalidInputException
	{
		super.acceptRecord();
		System.out.println("Enter a No of hours:");
		//noOfHours = sc.nextInt();
		setNoOfHours(sc.nextInt());
		System.out.println("Enter Charges per hour:");
		//chargesPerHours = sc.nextInt()
        setChargesPerHours(sc.nextInt());;
		System.out.println("------------------------------------");
	}
	
	public void displayRecord()
	{
		super.displayRecord();
		System.out.println("NO of Hours:"+noOfHours);
		System.out.println("Charges per Hours:"+chargesPerHours);
		System.out.println("------------------------------------");

	}
}
class LabStaff extends Staff
{
	private int salary;
	public LabStaff(int id,String name,int s)
	{
		//super();
		//this.id = id;
		//this.name = name;
		setId(id);
		setName(name);
		this.salary = s;
	}
	public LabStaff() {
		// TODO Auto-generated constructor stub
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) throws InvalidInputException{
		if(salary < 0)
			throw new InvalidInputException("Salary",salary);
		this.salary = salary;
	}
	public void acceptRecord() throws InvalidInputException
	{
		super.acceptRecord();
		System.out.println("Enter a salary:");
		//salary = sc.nextInt();
		setSalary(sc.nextInt());
		System.out.println("------------------------------------");
	}
	public void displayRecord()
	{
		super.displayRecord();
		System.out.println("Salary:"+salary);
		System.out.println("------------------------------------");

	}
	
}
public class Program {
	public static Scanner sc = new Scanner(System.in);
	public static int menuList()
	{
		int ch;
		System.out.println("0.Exit");
		System.out.println("1.Add Teaching Staff");
		System.out.println("2.Add Lab Staff");
		System.out.println("3.Display All Teaching Staff");
		System.out.println("4.Display All Lab Staff");
		System.out.println("5.Find Specific Teaching Staff");
		System.out.println("6.Find Specific Lab Staff");
		System.out.println("7.Display teaching staff who worked for highest hours");
		System.out.println("8.Display lab staff who hav lowest Salary");
		
		System.out.println("Enter a Choice:");
		ch = sc.nextInt();
		return ch;

	}
	public static void main(String[] args) 
	{
		int ch;
		
		TeachingStaff[] arr = new TeachingStaff[2];
		//TeachingStaff[] arr;
		LabStaff[] arr1 = new LabStaff[2];
		
		int count = 0;
		
		while((ch = menuList())!= 0)
		{
			try {
			switch(ch)
			{				
			case 1:
				for(int i = 0; i < arr.length; i++)
			    {
			        if(arr[i] == null)
			        {
			            arr[i] = new TeachingStaff();
			            arr[i].acceptRecord();
			        }
			    }
				break;
				
			case 2:
				for(int i = 0; i < arr1.length; i++)
				{
					if(arr1[i] == null)
					{
						arr1[i] = new LabStaff();
					    arr1[i].acceptRecord();
					}
				}
				break;
				
			case 3:
				for(int i = 0; i < arr.length; i++)
				{
					if(arr[i] != null)
						arr[i].displayRecord();;
				}
				break;
				
			case 4:
				for(int i = 0; i < arr1.length; i++)
				{
					//arr1[i] = new LabStaff();
					if(arr1[i] != null)
						arr1[i].displayRecord();;
				}
				break;
				
			case 5:
			  System.out.println("Enter a Teaching staff id:");
			  int key = sc.nextInt();
			  boolean found = false;
				for(int i = 0; i < arr.length; i++)
				{
					if(arr[i]!=null && arr[i].getId() == key)
						arr[i].displayRecord();
					    found = true;
					    break;
					//System.out.println("Staff Not FOUND...");
				}
				if(!found)
				{
					System.out.println("Staff Not Found..!!");
				}
				break;
				
			case 6:
				System.out.println("Enter a Lab staff id:");
				  int lab = sc.nextInt();
				  boolean found1 = false;
					for(int i = 0; i < arr1.length; i++)
					{
						if(arr1[i]!=null && arr1[i].getId() == lab)
							arr1[i].displayRecord();
						    found1 = true;
						    break;
					}
					if(!found1)
						System.out.println("Staff Not FOUND...");
					break;
					
			case 7:
				int max = 0;
				for(int i = 0; i < arr.length; i++ )
				{
					if(arr[i].getChargesPerHours() > arr[max].getChargesPerHours())
					{
						max = i;
					}
				}
				System.out.println("Teaching Staff who worked highest Hours:");
				arr[max].displayRecord();
				break;
				
			case 8:
				int min = 0;
				for(int i = 0; i < arr1.length; i++)
				{
					if(arr1[i].getSalary() < arr1[min].getSalary())
					{
						min = i;
					}
				}
				System.out.println("Lab Staff who have lowest Salary");
				arr1[min].displayRecord();
				break;
			default:
				System.out.println("Invalid Choic...!!");
				continue;
			}
			}catch(InvalidInputException e)
			{
				System.out.println("Field:"+e.getInvalidField());
				System.out.println("Value:"+e.getInvalidValue());
				System.out.println("Message:"+e.getMessage());
			}
		}
		
	}

}
