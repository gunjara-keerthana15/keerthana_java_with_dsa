package PRACTICE;


public class overridings {
	void run() {
		System.out.println("Parent Method");
		
	}  
	}  						

	class OverridingS extends overridings{  //Sub-Class
	   void run()  //2
	   {
		   System.out.println("Child Method");
	   }  
	   
	  public static void main(String args[]){  
		OverridingS obj = new OverridingS();	
		  obj.run();  
		overridings obj1 = new overridings();
		obj1.run();
		}  
	}

