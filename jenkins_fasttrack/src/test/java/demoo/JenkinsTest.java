package demoo;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class JenkinsTest {
	@Test
	public void launch()
	{
		Reporter.log("empty browser launched",true);
	}

}
