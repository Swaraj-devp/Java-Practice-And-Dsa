package new_Featuresinterface;

public class Jio1 implements Simcard1{

	@Override
	public void sms() {
 
		System.out.println("jio sms specific logic");
	}

	@Override
	public void videocall() {

		System.out.println("jio video call specific logic");
	}
	
	public static void main(String[] args) {
		   Jio1 jio = new Jio1();
		   jio.videocall();
		   jio.sms();
		   
		   Simcard1.call();
	}
	
	

}
