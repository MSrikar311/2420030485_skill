package firstproject;

public class BoxingExapmle {
	public static void main (String[] args) {
		int a = 10;
		Integer obj = a;
		System.out.println("AutoboxedInteger." + obj);
		//Unboxing
		Integer obj2 = 50;
		int b = obj2;
		System.out.println("UnboxedInteger." + b);
	}

}
