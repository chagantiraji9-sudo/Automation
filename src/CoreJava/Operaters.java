package CoreJava;



public class Operaters {

	public static void main(String[] args) {
		//Arithmetic operators
         int a =18;
         int b =32;
         System.out.println(a+b);// addition value
         System.out.println(a-b);// subtraction value
         System.out.println(a*b);//multiplication value
         System.out.println(a/b);// quotient value
         System.out.println(a%b);// remainder value
         
         //comparison operators
         System.out.println(a<b);//less than
         System.out.println(a>b);//greater than
         System.out.println(a!=b);//not equal
         System.out.println(a==b);//equal to
         
         //Logical Operators
         boolean r=true;
         boolean s=false;
         System.out.println(r&&s);// both values must be true
         System.out.println(r||s);// either one value is true
         System.out.println(!r);// not p
         System.out.println(!s);// not q
         
         // increment and decrement operators
         int i = 14;
         i++;
         System.out.println(i);//15
         i--;
         System.out.println(i);//14
         i+=3;
         System.out.println(i);//17
         ++i;
         System.out.println(i);//18
         i-=6;
         System.out.println(i);//12
         --i;
         System.out.println(i);//11
         i-=0;
         System.out.println(i);//11
         i*=8;

         
	}
	

}
