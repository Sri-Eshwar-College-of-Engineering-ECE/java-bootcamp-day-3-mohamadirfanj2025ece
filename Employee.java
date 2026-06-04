package irfan;

public class Employee {
	    String employeeName;
	    static int count = 0;

	    Employee(String employeeName) {
	        this.employeeName = employeeName;
	        count++;
	    }

	    void display() {
	        System.out.println("Employee Name: " + employeeName);
	    }

	    public static void main(String[] args) {
	        Employee e1 = new Employee("IRFAN");
	        Employee e2 = new Employee("IMRAN");
	        Employee e3 = new Employee("JAVITH");

	        e1.display();
	        e2.display();
	        e3.display();

	        System.out.println("Total Employees: " + count);
	    }
}
