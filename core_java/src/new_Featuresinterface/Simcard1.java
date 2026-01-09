package new_Featuresinterface;

public interface Simcard1 {

	public static  void call() {

		System.out.println(" static methods calls logic");
		
	}
	public void sms(); 
	
	public void videocall() ;
	
	default void voicecall() {
	}
		
	
	
		
	
}
