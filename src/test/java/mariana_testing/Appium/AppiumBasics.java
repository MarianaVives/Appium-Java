package mariana_testing.Appium;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumBasics {
	@Test
	public void AppiumTest() throws MalformedURLException, URISyntaxException {
		//Android Driver object of the class
		//Appium code -> Send to Appium server -> Mobile / Server 4723
		URL server = new URI("http://127.0.0.1:4723").toURL();
		//UIAutomator class provides the capabilities options
		UiAutomator2Options options = new UiAutomator2Options();
		options.setDeviceName("marianaEmulator");
		options.setApp("//Users//admin//Appium Eclipse Workspace//Appium//src//test//java//resources//ApiDemos-debug.apk");
		AndroidDriver driver = new AndroidDriver(server, options);
	}
}
