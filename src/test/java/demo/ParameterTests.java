package demo;

import org.testng.annotations.Test;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;



@Test
public class ParameterTests {
	@Parameters({"browser","env"})
	public void showParas(@Optional("chrome")String browser,@Optional("Test")String env) {
		System.out.println("Browser= "+browser);
		System.out.println("Env= "+env);
	}
}
