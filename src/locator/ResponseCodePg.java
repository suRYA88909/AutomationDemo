package locator;

import java.net.HttpURLConnection;
import java.net.URI;
import org.junit.Test;


public class ResponseCodePg {
	String link="https://www.facebook.com";
	@Test
	public void responsecode()throws Exception{
		URI ob=new URI(link);
		HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
		int responsecode=con.getResponseCode();
		System.out.println(responsecode);
		if(responsecode==200) {
			System.out.println(link+"-------->is a successful link");
		}
		else if(responsecode==404)
		{
			System.out.println("Broken links");
		}
		else {
			System.out.println("other links");
		}
		
		
	}
	
	
	
	

}
