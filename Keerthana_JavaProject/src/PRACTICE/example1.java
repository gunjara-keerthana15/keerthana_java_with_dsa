package PRACTICE;

public class example1 {

	public static void main(String[] args) {
bankp obj; 
		
		obj=new SBI();  
		System.out.println("SBI Rate of Interest: "+obj.getRateOfInterest()); 
		
		obj=new icici();  
		System.out.println("ICICI Rate of Interest: "+obj.getRateOfInterest());
		
		obj=new HDFC();  
		System.out.println("HDFC Rate of Interest: "+obj.getRateOfInterest());
	}
// TODO Auto-generated method stub

}

