package new_Featuresinterface;

public class Jio implements simcard{
	
	@Override
	public  void call() {

		System.out.println("jio specific sms logic");
	}
	
	@Override
	public void sms() {
    System.out.println("jio specific sms logic");		
	}

	@Override
	public void videocall() {
		
		System.out.println("jio specific videocall logic");
	}
	
	public static void main(String[] args) {
	  Jio j = new Jio();
	  j.call();
	  j.sms();
	  j.videocall();
	}
}
