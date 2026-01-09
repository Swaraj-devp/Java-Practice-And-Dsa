package new_Featuresinterface;

public interface simcard {


	
	public  void call();
	public void sms();
		
	
	default void videocall() {
		System.out.println("initial logic");
	}
	
	
	
		//Default and static method adds in  interface
		
		
	}


