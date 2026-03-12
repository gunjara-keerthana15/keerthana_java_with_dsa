package stringprogram1;

public class StringFunctions1 {

	public static void main(String[] args) {
		String s1="Venkatesh";  		
		String s2="Venkatesh";  
		String s3="Vivek";  			
        
		System.out.println(s1.compareTo(s2));	//0  
		System.out.println(s1.compareTo(s3));	//-4 
		System.out.println(s3.compareTo(s1));	//4

	}

}
