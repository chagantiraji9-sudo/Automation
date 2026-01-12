package OOPS;

public class MethodOveridingChildClass extends MethodOverridingParentClass{
	public void myMethod(){
		System.out.println("I am a method from Child Class");
	}
  public static void main(String [] args){
		
		/* When parent class reference refers to the child class object
		 * then the method of the child class (overriding method) is called.
		 * This we call as runtime polymorphism
		 */
        MethodOverridingParentClass obj = new MethodOveridingChildClass();
        //it calls the child class method 
        obj.myMethod();
        
        /* When Parent class reference refers to the parent class object
		 * then the method of parent class (overriden method) is called.
		 */
        MethodOverridingParentClass obj1 = new MethodOverridingParentClass();
        //it calls the parent class method
        obj1.myMethod();
        
         }
}
