package PRACTICE;


public class hondabike extends bikeabstract{
	 void run()
	 {
		 		 System.out.println("running safely..");
	 }

	 public static void main(String args[]){
	  bikeabstract obj = new hondabike();
	  obj.run();
	 }

}
