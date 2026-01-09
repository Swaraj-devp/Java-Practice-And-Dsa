package new_Featuresinterface;

public class Airtel implements simcard {
	

	@Override
	public void call() { 
      System.out.println("airtels call specific logic");		
	}
	
	@Override
	public void sms() {
     System.out.println("airtels sms specific logic");		
	}
	
	
	
	
	public static void main(String[] args) {
		Airtel a = new Airtel();
		a.call();
		a.sms();
	}
	
	
}


