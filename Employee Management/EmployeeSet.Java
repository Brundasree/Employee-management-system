import java.lang.reflect.Array;
import java.util.ArrayList;

public class EmployeeSet implements Employee {

    ArrayList<Integer> employeeID = new ArrayList<>();
    ArrayList <String> EmployeeName = new ArrayList<>();
    ArrayList<String> Empdepartment = new ArrayList<>();
    ArrayList<Double> Salary = new ArrayList<>();
	
	@Override
	public void addId(int id) {
		// TODO: implement this method
        employeeID.add(id);
	}
	@Override
	public void addEmployee(String name) {
		// TODO: implement this method

        EmployeeName.add(name);
	}
    
	@Override
	public void addDepartment(String department) {
        Empdepartment.add(department);
		
	}
    @Override
	public void setsalary(double salary) {
        Salary.add(salary);
	
	}

    @Override
	public void displayid() {
        System.out.println("EmployeID: "+employeeID);
	
      
	}
    @Override
	public void displayEmployee() {
        System.out.println("Employee name: "+EmployeeName);
	
	}


	@Override
	public void displayDepartment() {
        System.out.println("Department: "+Empdepartment);
    }

	
	
	@Override
	public void displaySalary() {
        System.out.println("Salary: "+Salary);
	
	}
@Override
    public void DisplayAll(){
System.out.println( "ID: "+employeeID+", NAme:  "+EmployeeName+", Department: "+Empdepartment+", Salary: "+Salary);
    }
}
