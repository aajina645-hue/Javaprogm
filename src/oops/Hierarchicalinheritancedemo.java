package oops;

class Member{
	String name;
	int age;
	long phoneno;
	String address;
	double salary;
	public void printdetails() {
		System.out.println("Name="+name);
		System.out.println("Age="+age);
		System.out.println("Phoneno="+phoneno);
		System.out.println("Address="+address);
		System.out.println("Salary="+salary);
	}
}
class Employee extends Member{
	String specialization;
	public void employeemethd() {
		System.out.println("Specialization="+specialization);
	}
}

class Manager extends Member{
	String department;
	
	public void managermethd() {
		System.out.println("Department="+department);
	}
	
}
public class Hierarchicalinheritancedemo {

	public static void main(String[] args) {
		 Employee e = new Employee();
	        e.name = "amana";
	        e.age = 22;
	        e.phoneno = 9876543210l;
	        e.address = "kollam";
	        e.salary = 30000;
	        e.specialization = "clerk";

	        System.out.println("employee details");
	        e.printdetails();
	        e.employeemethd();

	       

	        Manager m = new Manager();
	        m.name = "Anu";
	        m.age = 35;
	        m.phoneno = 9123456789l;
	        m.address = "trivandrum";
	        m.salary = 60000;
	        m.department = "manager";

	        System.out.println("Manager Details");
	        m.printdetails();
	        m.managermethd();

	}

}
