class Calculator{

public static void main(String[] cal){
	add(43,98);
	sub(65,32);
	multiply(7,6);
	divide(49,7);
	mod(25,5);
	expo(2,4);
}
public static void add(int num1, int num2){
	int total = num1 + num2;
	System.out.println(total);
	}
	
public static void sub(int num1 , int num2){
	int result = num1 - num2;
	System.out.println(result);
	}
public static void multiply(int num1 , int num2){
	int product = num1 * num2;
	System.out.println(product);
}
public static void divide(int num1 , int num2){
	 int result = num1 / num2;
	 System.out.println(result);
}
public static void mod( int num1 ,int num2){
	int res = num1 % num2;
	System.out.println(res);
}
public static void expo( int num1 ,int num2){
	int result = num1 ^ num2;
		System.out.println(result);
}
}