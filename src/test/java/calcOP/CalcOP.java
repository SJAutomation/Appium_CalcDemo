package calcOP;

import java.net.URI;
import java.net.URL;


import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.android.AndroidDriver;


public class CalcOP {

private static AndroidDriver driver;

	public static void main(String[] args)  throws Exception{
	
		DesiredCapabilities dc=new DesiredCapabilities();
		dc.setCapability(CapabilityType.BROWSER_NAME,"");
		dc.setCapability("deviceName", "Redmi");
		dc.setCapability("platformName", "Android");
		dc.setCapability("platformVersion", "7.1.2");
		dc.setCapability("appPackage", "com.miui.calculator");
		dc.setCapability("appActivity", "com.miui.calculator.cal.CalcultorActivity");
		
		URL url=URI.create("http://127.0.0.1:4723/").toURL();
		
		driver=new AndroidDriver(url,dc);
		
		Thread.sleep(2000);
	}

}
