package today2;

public class B {

	public static void main(String[] args) {
	
		int num1=5;
		int num2=4;
		System.out.println("real number ");
		System.out.println( "Num1=" +num1);
		System.out.println("Num2=" +num2);
		int temp =num1;
		num1=num2;
		num2=temp;
		System.out.println("swap number");
		System.out.println("Num1=" +num1);
		System.out.println("Num2=" +num2);
	}

}
