package new_Featuresinterface;

public class Airtel1 implements Simcard1 {

	@Override
	public void sms() {

		System.out.println("sms airtel ");
	}
	

	@Override
	public void videocall() {
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void voicecall() {
		
		System.out.println("airtel voic call");
	}
	

	public static void main(String[] args) {
		Simcard1.call();
		
		Airtel1 airtel =new Airtel1(); 
		airtel.sms();
		airtel.videocall();
		airtel.voicecall();
		
		
		
		
		


		
	}
	
}


