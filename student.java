package irfan;

public class student {
	    String name;
	    int rollNo;

	    void display() {
	        System.out.println("Name: " + name);
	        System.out.println("Roll No: " + rollNo);
	    }

	    public static void main(String[] args) {
	        student s1 = new student();
	        s1.name = "IRFAN";
	        s1.rollNo = 101;

	        student s2 = new student();
	        s2.name = "IMRAN";
	        s2.rollNo = 102;

	        s1.display();
	        s2.display();
	    }
}
