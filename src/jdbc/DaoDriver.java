package jdbc;

import java.util.Scanner;

import com.tap.dao.EmployeeDAOImpl;
import com.tap.dto.Employee;

public class DaoDriver {

	public static void main(String[] args) {

		EmployeeDAOImpl emplDAOImpl = new EmployeeDAOImpl();
//		List<Employee> employees = emplDAOImpl.getEmployees();
//		
//		for(Employee e : employees) {
//			System.out.println(e);
//		}
		
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter the employee id to be updated:");
		int id = scan.nextInt();
		
		Employee e = emplDAOImpl.getEmployee(id);
		System.out.println(e);
		
		System.out.println("Enter salary to be updated:");
		int newSalary = scan.nextInt();
		
		e.setSalary(newSalary);
		
		System.out.println(emplDAOImpl.updateEmployee(e));
				
	}

}
