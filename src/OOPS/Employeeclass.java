package OOPS;

public class Employeeclass {

	int EmpId;
	String Ename;
	String Ejob;
	int Esal;

    Employeeclass(String Ename,int EmpId,String Ejob,int Esal)
	
	{
	      this.Ename = Ename;
	      this.EmpId = EmpId;
	      this.Ejob = Ejob;
	      this.Esal = Esal;
	      
	}
	
	void Display()
	{
		System.out.println("Employee Id is : " +  EmpId);
		System.out.println("Employee Name IS : " +  Ename);
		System.out.println("Employee Job is : " +  Ejob);
		System.out.println("Employee Salary is : " +  Esal);
	}
	
	void show()
	{
		System.out.println("Next Employee Data is : ");
	}
	public static void main(String[] args) {
	  Employeeclass Emp1 = new Employeeclass ("Raaji",98575,"Testing",25000);	
      Emp1.Display();
      Emp1.show();
      
      Employeeclass Emp2 = new Employeeclass ("harshitha",5678,"Python",30000);	
      Emp2.Display();
      Emp2.show();
      
      Employeeclass Emp3 = new Employeeclass ("Sumanth",6547,"Java",45000);	
      Emp3.Display();
      Emp3.show();
	}

}
