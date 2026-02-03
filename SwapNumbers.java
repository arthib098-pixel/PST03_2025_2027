package PST;

public class SwapNumbers {

	public static void main(String[] args) {
		int a = 5;
		int b =10;
		
		a = a+b;
		b = a-b;
		a = a-b;
		
		System.out.println("After Swapping:a="+ a +" b" + b);
		
	}
}
