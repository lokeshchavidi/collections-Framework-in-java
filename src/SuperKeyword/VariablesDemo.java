package SuperKeyword;

public class VariablesDemo {
	int Age = 23;
	static String companyName = "PGSN";
	
	public  void Display() {
		String name ="lokesh";
		
		System.out.println("Name: "+name);
		System.out.println("Current Age: " +Age );
		System.out.println("Company Name:"+companyName);
	}
	public static void main(String[] args) {
		VariablesDemo v1 = new VariablesDemo();
		v1.Display();
	}
}
