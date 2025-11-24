package mapPractice.CompanyExample;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Company {

	public static void main(String[] args) {
		Map<String, Map<String, Map<String, Integer>>> company = new HashMap<>() ;
		
		
		//inserting employee in IT dept
		Map<String, Map<String, Integer>> it= new HashMap<>() ;
		
		Map<String, Integer> employeeOfIt= new HashMap<>() ;
		employeeOfIt.put("Shruti", 1000000) ;
		employeeOfIt.put("Amruta", 10) ;
		employeeOfIt.put("Pranali", 500000) ;
		
		it.put("IT dept", employeeOfIt) ;
		
		
		
		//Inserting employee in Hr dept
		Map<String, Map<String, Integer>> hr= new HashMap<>() ;
		
		Map<String, Integer> employeeOfHr= new HashMap<>() ;
		employeeOfHr.put("Riya", 800000);
		employeeOfHr.put("Sneha", 300000);
		employeeOfHr.put("Pooja", 600000);
		
		hr.put("HR department" , employeeOfHr);
		
		//sales
		Map<String, Map<String, Integer>> sales= new HashMap<>() ;
		Map<String, Integer> employeeOfSales= new HashMap<>() ;
		employeeOfSales.put("ABC", 30000) ;
		employeeOfSales.put("dca", 15000) ;
		employeeOfSales.put("ABCj", 20000) ;
		employeeOfSales.put("ABCs", 30000) ;
		
		Map<String, Map<String, Integer>>allDept= new HashMap<>() ;
		allDept.put("Sales", employeeOfSales) ;
		allDept.put("HR", employeeOfHr) ;
		allDept.put("IT", employeeOfIt) ;
		
		company.put("Webdirekt", allDept) ;
		
		
		
//		for(Map.Entry<String, Map<String, Map<String, Integer>>> companyEntry:company.entrySet())
//		{
//			Map<String, Map<String, Integer>>dept =companyEntry.getValue() ;
//			for(Map.Entry<String, Map<String, Integer>> department:dept.entrySet())
//			{
//				String dName=department.getKey() ;
//				Map<String, Integer> emps=department.getValue() ;
//				System.out.print("\n"+dName+"-> ");
//				
//				  for (Map.Entry<String, Integer> empEntry : emps.entrySet()) {
//			            String empName = empEntry.getKey();
//			            int salary = empEntry.getValue();
//
//			            System.out.print(empName + " (" + salary + ") ");
//				  }
//				
//			}
//		}
//		printAllEmployeeDeptWise(company);
//		totalSalaryPerDept(company);
//		averageSalaryperDept(company) ;
		higestPaidEmployeeInDept(company) ;
		
		
		
		
		
	}
	public static void printAllEmployeeDeptWise(Map<String, Map<String, Map<String, Integer>>> company) {
		
		for (Map.Entry<String, Map<String, Map<String, Integer>>> companyEntry : company.entrySet()) 
		{
			Map<String, Map<String, Integer>>dept=companyEntry.getValue() ;
			for(Map.Entry<String, Map<String, Integer>> deptEntry:dept.entrySet())
			{
				System.out.println("Department Name -> "+deptEntry.getKey());
				for(Map.Entry<String, Integer> empEntry:deptEntry.getValue().entrySet())
				{
					System.out.println(empEntry.getKey());
				}
				
			}
			
		}
		
	}
	
	public static void totalSalaryPerDept(Map<String, Map<String, Map<String, Integer>>> company) {
		Iterator<Map.Entry<String, Map<String, Map<String, Integer>>>> companyIterator=company.entrySet().iterator() ;
		
		while(companyIterator.hasNext())
		{
			Map.Entry<String, Map<String, Map<String, Integer>>> compENtry=companyIterator.next() ;
			Map<String, Map<String, Integer>> dept =compENtry.getValue() ;
			for(Map.Entry<String, Map<String, Integer>> deptEntry:dept.entrySet())
			{
			System.out.println("Department: "+deptEntry.getKey());
			int totalSalary=0 ;
			
				Map<String, Integer> emp=deptEntry.getValue() ;
				
				for(Map.Entry<String, Integer>empENrty:emp.entrySet())
				{
					totalSalary+=empENrty.getValue() ;
				}
				System.out.println(totalSalary);
			}
			
			
		}
		
	}
	
	public static void averageSalaryperDept(Map<String, Map<String, Map<String, Integer>>> company)
	{
	Iterator<Map.Entry<String, Map<String, Map<String, Integer>>>> companyIterator=company.entrySet().iterator() ;
		
		while(companyIterator.hasNext())
		{
			Map.Entry<String, Map<String, Map<String, Integer>>> compENtry=companyIterator.next() ;
			Map<String, Map<String, Integer>> dept =compENtry.getValue() ;
			for(Map.Entry<String, Map<String, Integer>> deptEntry:dept.entrySet())
			{
			System.out.println("Department: "+deptEntry.getKey());
			int totalSalary=0 ,empCount=0;
			
				Map<String, Integer> emp=deptEntry.getValue() ;
				
				for(Map.Entry<String, Integer>empENrty:emp.entrySet())
				{
					totalSalary+=empENrty.getValue() ;
					empCount++ ;
				}
				System.out.println("Average salary of Dept: "+totalSalary/empCount);
			}
			
			
		}
		
		
	}
	
	public static void higestPaidEmployeeInDept(Map<String, Map<String, Map<String, Integer>>> company ) 
	{
		for(Map.Entry<String, Map<String, Map<String, Integer>>> companyEntry:company.entrySet())
		{
			Map<String, Map<String, Integer>> dept=companyEntry.getValue() ;
			for(Map.Entry<String, Map<String, Integer>> deptEntry:dept.entrySet())
			{
				System.out.println("Dept Name: "+deptEntry.getKey());
				Map<String, Integer> employee=deptEntry.getValue() ;
				int max=Integer.MIN_VALUE ;
				for(Integer empValueSal:employee.values())
				{
					if (max<empValueSal) {
						max=empValueSal ;
					}
				}
				System.out.println("Higest paid Employee salary is: "+max);
			}
		}
	}
	
	
	
	
	
}
