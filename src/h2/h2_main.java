package h2;

public class h2_main {
	public static void main(String[] args) {
	int input =1;
	
	
	boolean x = false,y = false,a = false,b = false,c = false;
	switch(input) {
	case 0:
		c= true;
		break;

	case 1:
		y= true;
		b= true;
		break;


	case 10:
		x= true;
		b= true;
		c= true;
		break;



	case 11:
		x= true;
		y= true;
		a= true;
		b= true;
		break;

	}
	System.out.println("X:"+x);
	System.out.println("Y:"+y);
	System.out.println("A:"+a);
	System.out.println("B:"+b);
	System.out.println("C:"+c);
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	}
}